export const UserRole = { USER: "USER", ARTIST: "ARTIST", ADMIN: "ADMIN" };
export const AccountStatus = {
  UNVERIFIED: "UNVERIFIED",
  ACTIVE: "ACTIVE",
  SUSPENDED: "SUSPENDED",
  DELETED: "DELETED",
};

export interface AuthUserDTO {
  id: number;
  email: string;
  username: string;
  displayName: string;
  role: typeof UserRole;
  status: typeof AccountStatus;
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string;
  user: AuthUserDTO;
}
