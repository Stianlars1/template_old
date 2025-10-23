package app_name.core.service

import org.springframework.dao.DataIntegrityViolationException
import org.springframework.stereotype.Service
import java.text.Normalizer
import java.util.*
import java.util.regex.Pattern

@Service
class PermalinkService(
) {

    /** Override only the tricky chars Normalizer misses. Keep it small. */
    private val specialMap = mapOf('ß' to "ss", 'œ' to "oe", 'æ' to "ae")

    /** Pre-compiled patterns */
    private companion object {
        val COMBINING = Pattern.compile("\\p{InCombiningDiacriticalMarks}+")
        val NON_ALNUM = Pattern.compile("[^a-z0-9\\-\\s]+")
        val WHITESPACE = Pattern.compile("\\s+")
        val HYPHENS = Pattern.compile("-+")
        const val MAX_LENGTH = 200
        val RESERVED = setOf("admin", "api")
    }

    fun generatePermalink(title: String): String {
        var slug = title.lowercase(Locale.getDefault())

        /* 1. Override manual map */
        slug = buildString {
            for (c in slug) append(specialMap[c] ?: c)
        }

        /* 2. Strip diacritics */
        slug = Normalizer.normalize(slug, Normalizer.Form.NFD)
        slug = COMBINING.matcher(slug).replaceAll("")

        /* 3. Normal cleanup */
        slug = slug
            .replace("&amp;", "-")
            .replace("&", "-")
            .replace("'", "")

        slug = NON_ALNUM.matcher(slug).replaceAll("-")
        slug = WHITESPACE.matcher(slug).replaceAll("-")
        slug = HYPHENS.matcher(slug).replaceAll("-")
        slug = slug.trim('-').take(MAX_LENGTH)

        /* 4. Fallback for empty result */
        return slug.ifBlank { "n-a" }
    }

    /**
     * Returns a slug that does **not** exist in DB.
     * Still enforce a unique index on the column!
     */
    fun generateUniquePermalink(base: String): String {
        var counter = 1
        var candidate = base.ifBlank { "n-a" }.let { ensureNotReserved(it) }


        // Todo: Uncomment this when you have a repository to check against
/*        while (articleRepository.existsBySlug(candidate)) {
            counter++
            candidate = ensureNotReserved("$base-$counter")
        }*/
        return candidate
    }

    fun generateUniquePermalinkFromTitle(title: String): String =
        try {
            generateUniquePermalink(generatePermalink(title))
        } catch (ex: DataIntegrityViolationException) {
            // Collided between check & insert – retry once
            generateUniquePermalink(generatePermalink("$title $${System.nanoTime()}"))
        }

    private fun ensureNotReserved(slug: String) =
        if (slug in RESERVED) "$slug-1" else slug
}
