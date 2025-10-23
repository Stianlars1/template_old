import { deleteSession } from "@/app/actions/auth/session";
import { redirect } from "next/navigation";

export async function logout() {
  await deleteSession();
  return redirect("/login");
}
