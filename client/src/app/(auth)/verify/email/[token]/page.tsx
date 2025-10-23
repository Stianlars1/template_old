import { verifyEmail } from "@/app/actions/auth/verifyEmail";
import { Suspense } from "react";
import { GlassyWrapper } from "@/components/ui/glassyWrapper/glassyWrapper";
import { NewTokenButton } from "@/app/(auth)/verify/email/[token]/newTokenButton";

export default async function Page({
  params,
}: {
  params: Promise<{ token: string }>;
}) {
  const token = (await params).token;
  console.log("Token:", token);

  const verifyResponse = await verifyEmail(token);
  const isExpired = checkIfExpired(verifyResponse.message);

  if (!verifyResponse.success && verifyResponse.message.length && isExpired) {
    return (
      <GlassyWrapper>
        <div>
          <h1>Invalid or expired token</h1>
          <p>Please request a new verification link</p>
        </div>

        <NewTokenButton />
      </GlassyWrapper>
    );
  }

  return (
    <GlassyWrapper>
      <Suspense fallback={<h1>Verifying Email...</h1>}>
        {verifyResponse.success && <h1>{verifyResponse.message}</h1>}
      </Suspense>
    </GlassyWrapper>
  );
}

const checkIfExpired = (message: string) => {
  return message.includes("Invalid or expired");
};
