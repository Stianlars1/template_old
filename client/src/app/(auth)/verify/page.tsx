import { permanentRedirect } from "next/navigation";

export default async function Verify() {
  return permanentRedirect("/");
}
