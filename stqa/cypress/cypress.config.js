const { defineConfig } = require("cypress");

module.exports = defineConfig({
  e2e: {
    baseUrl: process.env.BASE_URL || "http://localhost:3000",
    viewportWidth: 1365,
    viewportHeight: 900,
    video: true,
    screenshotOnRunFailure: true
  }
});