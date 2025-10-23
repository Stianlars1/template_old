import { ResendEmailVerification } from "@/app/(auth)/verify/email/resend/ResendEmailVerification";
import { Suspense } from "react";

export default async function ResendEmailVerificationPage() {
  return (
    <Suspense fallback={<></>}>
      <ResendEmailVerification />
    </Suspense>
  );
}
