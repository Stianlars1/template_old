export {};

declare global {
  interface Window {
    google: {
      accounts: {
        id: {
          initialize: (config: {
            client_id: string;
            callback: (response: { credential: string }) => void;
            auto_select?: boolean;
            cancel_on_tap_outside?: boolean;
            ux_mode?: string;
          }) => void;
          renderButton: (
            container: HTMLElement | null,
            options: {
              theme: string;
              size: string;
              type?: string;
              text?: string;
              shape?: string;
              logo_alignment?: string;
              width?: number;
              height?: string | number;
              longtitle?: boolean;
            },
          ) => void;
          prompt: () => void;
        };
      };
    };
  }
}
