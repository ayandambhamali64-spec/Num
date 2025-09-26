from playwight.sync_api import sync_playwright

with (sync_playwright() as p):
    browser = p.chromium.launch(headless=False
                                )# set headless=True if you dont want to see the browser
    page = browser.new_page()
    page.goto(https//.www.google.com)
    print('page tittle:', page.tittle())
    browser.close()

