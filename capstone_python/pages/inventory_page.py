"""
pages/inventory_page.py
-----------------------
Page Object for the SauceDemo products / inventory page.
"""

from selenium.webdriver.common.by import By
from selenium.webdriver.remote.webdriver import WebDriver
from utils.helpers import click_element, wait_for_element, pause


class InventoryPage:
    # ── Locators ────────────────────────────────────────────────────────── #
    PAGE_TITLE          = (By.CLASS_NAME, "title")
    # First "Add to cart" button on the page
    FIRST_ADD_TO_CART   = (By.XPATH,
                           "(//button[contains(@class,'btn_inventory')])[1]")
    CART_ICON           = (By.CLASS_NAME, "shopping_cart_link")
    CART_BADGE          = (By.CLASS_NAME, "shopping_cart_badge")
    BURGER_MENU         = (By.ID,        "react-burger-menu-btn")

    def __init__(self, driver: WebDriver):
        self.driver = driver

    # ── Queries ─────────────────────────────────────────────────────────── #

    def get_page_title(self) -> str:
        from utils.helpers import get_text
        return get_text(self.driver, *self.PAGE_TITLE)

    def get_cart_count(self) -> str:
        """Return the badge number on the cart icon (e.g. '1')."""
        badge = wait_for_element(self.driver, *self.CART_BADGE)
        return badge.text.strip()

    # ── Actions ─────────────────────────────────────────────────────────── #

    def add_first_item_to_cart(self) -> None:
        """Click the Add to Cart button of the first product."""
        click_element(self.driver, *self.FIRST_ADD_TO_CART)

    def click_cart_icon(self) -> None:
        pause(0.5)
        click_element(self.driver, *self.CART_ICON)

    def open_menu(self) -> None:
        pause(0.5)
        click_element(self.driver, *self.BURGER_MENU)
