import { expect, test } from "@playwright/test";

test("opens the pilot map and reveals the Wall lore drawer", async ({ page }) => {
  await page.goto("/");
  await expect(page.getByRole("heading", { name: /Mythbound Atlas/i })).toBeVisible();
  const wallPin = page.getByLabel("The Wall", { exact: true });
  await wallPin.hover();
  await expect(page.getByText(/colossal northern barrier/i)).toBeVisible();
  await wallPin.click();
  const drawer = page.getByRole("dialog", { name: /The Wall/i });
  await expect(drawer).toBeVisible();
  await expect(drawer.getByText(/spoiler locked/i).first()).toBeVisible();
});
