import { permanentRedirect } from "next/navigation";

export default async function EmailPage() {
  return permanentRedirect("/");
}
