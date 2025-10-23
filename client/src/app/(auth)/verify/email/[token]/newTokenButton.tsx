"use client";

import { permanentRedirect } from "next/navigation";
import { Button } from "@/components/ui/button/button";

export const NewTokenButton = () => {
  const handleNewLinkClick = async () => {
    permanentRedirect("/verify/email/resend");
  };

  return (
    <Button onClick={handleNewLinkClick} variant={"primary"}>
      Request new verification link
    </Button>
  );
};
