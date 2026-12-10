describe("PRISM HOLD customer cart journey", () => {
  it("adds an in-stock product to the cart", () => {
    cy.visit("/");
    cy.get("body").should("be.visible");

    // Confirm selectors against the current storefront.
    // Prefer adding data-testid="product-card", "add-to-cart", and "cart-link"
    // to the UI for stable automation.
    cy.get('[data-testid="product-card"]', { timeout: 15000 })
      .should("have.length.greaterThan", 0)
      .first()
      .within(() => {
        cy.get('[data-testid="add-to-cart"]').click();
      });

    cy.get('[data-testid="cart-link"]').click();
    cy.get('[data-testid="cart-item"]').should("have.length.greaterThan", 0);
  });
});