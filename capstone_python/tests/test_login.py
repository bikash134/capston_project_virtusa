"""
tests/test_login.py
-------------------
Case Study: SauceDemo end-to-end test suite.

Test Steps
----------
1. Launch  https://www.saucedemo.com/
2. Verify  'SWAG LABS' text on the login page.
3. Login and add the first item to the cart.
4. Open cart and verify the item is present.
5. Open the burger menu and click Logout.
"""

import pytest
from pages.login_page     import LoginPage
from pages.inventory_page import InventoryPage
from pages.cart_page      import CartPage
from pages.menu_page      import MenuPage
from utils.helpers        import take_screenshot, pause


class TestSauceDemo:
    """End-to-end tests for the SauceDemo web application."""

    # ------------------------------------------------------------------ #
    # Test 01 – Verify 'SWAG LABS' text on the login page                #
    # ------------------------------------------------------------------ #
    def test_01_verify_swag_labs_text(self, setup):
        """
        GIVEN the browser is on https://www.saucedemo.com/
        WHEN  the login page loads
        THEN  the logo should display 'Swag Labs'
        """
        driver     = setup
        login_page = LoginPage(driver)

        logo_text = login_page.get_logo_text()
        print(f"\n[test_01] Logo text found: '{logo_text}'")

        take_screenshot(driver, "01_login_page")
        assert "Swag Labs" in logo_text, \
            f"Expected 'Swag Labs' in logo, but got: '{logo_text}'"

    # ------------------------------------------------------------------ #
    # Test 02 – Login and add first item to cart                          #
    # ------------------------------------------------------------------ #
    def test_02_add_item_to_cart(self, setup):
        """
        GIVEN the user is on the login page
        WHEN  valid credentials are entered and submitted
        AND   the first 'Add to cart' button is clicked
        THEN  the cart badge should show '1'
        """
        driver         = setup
        login_page     = LoginPage(driver)
        inventory_page = InventoryPage(driver)

        # Login
        login_page.login()
        pause(1.5)

        # Verify we reached the inventory page
        page_title = inventory_page.get_page_title()
        print(f"\n[test_02] Inventory page title: '{page_title}'")
        assert "Products" in page_title, \
            f"Login may have failed. Page title: '{page_title}'"

        take_screenshot(driver, "02_inventory_page")

        # Add the first product to cart
        inventory_page.add_first_item_to_cart()
        pause(1.0)

        cart_count = inventory_page.get_cart_count()
        print(f"[test_02] Cart badge count: '{cart_count}'")

        take_screenshot(driver, "02_item_added_to_cart")
        assert cart_count == "1", \
            f"Expected cart badge '1', but got: '{cart_count}'"

    # ------------------------------------------------------------------ #
    # Test 03 – Open cart and verify item is present                      #
    # ------------------------------------------------------------------ #
    def test_03_verify_item_in_cart(self, setup):
        """
        GIVEN an item has been added to the cart
        WHEN  the cart icon is clicked
        THEN  the cart page should display at least one item
        """
        driver         = setup
        inventory_page = InventoryPage(driver)
        cart_page      = CartPage(driver)

        inventory_page.click_cart_icon()
        pause(1.5)

        title = cart_page.get_page_title()
        print(f"\n[test_03] Cart page title: '{title}'")
        assert "Your Cart" in title, \
            f"Expected 'Your Cart' page, but got: '{title}'"

        item_present = cart_page.is_item_present()
        items        = cart_page.get_item_names()
        print(f"[test_03] Items in cart: {items}")

        take_screenshot(driver, "03_cart_page")
        assert item_present, "No items found in the cart!"

    # ------------------------------------------------------------------ #
    # Test 04 – Open menu and logout                                      #
    # ------------------------------------------------------------------ #
    def test_04_logout(self, setup):
        """
        GIVEN the user is on the cart (or any) page
        WHEN  the burger menu is opened and Logout is clicked
        THEN  the browser should return to the login page
        """
        driver         = setup
        inventory_page = InventoryPage(driver)
        menu_page      = MenuPage(driver)
        login_page     = LoginPage(driver)

        # Navigate back to inventory first (menu is on inventory page)
        driver.back()
        pause(1.5)

        inventory_page.open_menu()
        pause(1.2)

        take_screenshot(driver, "04_menu_open")

        menu_page.logout()
        pause(1.5)

        # Verify we are back on the login page
        logo_text = login_page.get_logo_text()
        print(f"\n[test_04] After logout, logo text: '{logo_text}'")

        take_screenshot(driver, "04_logged_out")
        assert "Swag Labs" in logo_text, \
            f"Logout failed – still not on login page. Logo: '{logo_text}'"
