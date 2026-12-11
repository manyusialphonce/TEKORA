import { defineConfig, globalIgnores } from "eslint/config";
import nextVitals from "eslint-config-next/core-web-vitals";

export default defineConfig([
  ...nextVitals,
  globalIgnores([".next/**", "apps/web/.next/**", "out/**", "build/**", "next-env.d.ts", "apps/api/**", "node_modules/**"]),
]);
