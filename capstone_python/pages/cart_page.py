

from selenium.webdriver.common.by import By
from selenium.webdriver.remote.webdriver import WebDriver
from utils.helpers import wait_for_element, is_element_present, pause


class CartPage:
    # ── Locators ────────────────────────────────────────────────────────── #
    CART_TITLE       = (By.CLASS_NAME, "title")
    CART_ITEM        = (By.CLASS_NAME, "cart_item")
    ITEM_NAME        = (By.CLASS_NAME, "inventory_item_name")

    def __init__(self, driver: WebDriver):
        self.driver = driver

    # ── Queries ─────────────────────────────────────────────────────────── #

    def get_page_title(self) -> str:
        from utils.helpers import get_text
        return get_text(self.driver, *self.CART_TITLE)

    def is_item_present(self) -> bool:
        """Return True if at least one cart item is displayed."""
        pause(0.5)
        return is_element_present(self.driver, *self.CART_ITEM)

    def get_item_names(self) -> list:
        """Return a list of item-name strings in the cart."""
        items = self.driver.find_elements(*self.ITEM_NAME)
        return [i.text.strip() for i in items]
