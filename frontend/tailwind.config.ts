import type { Config } from "tailwindcss";

const config: Config = {
  content: [
    "./app/**/*.{ts,tsx}",
    "./components/**/*.{ts,tsx}",
    "./lib/**/*.{ts,tsx}"
  ],
  theme: {
    extend: {
      colors: {
        parchment: "#d6bc83",
        ink: "#24180f",
        ember: "#a34d2d",
        frost: "#8aa0b8",
        verdigris: "#4e8f7f"
      },
      fontFamily: {
        display: ["Georgia", "Times New Roman", "serif"],
        body: ["Inter", "Segoe UI", "system-ui", "sans-serif"]
      },
      boxShadow: {
        rune: "0 0 36px rgba(138, 160, 184, 0.28)"
      }
    }
  },
  plugins: []
};

export default config;

