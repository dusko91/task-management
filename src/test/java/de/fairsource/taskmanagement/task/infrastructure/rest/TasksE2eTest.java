package de.fairsource.taskmanagement.task.infrastructure.rest;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import de.fairsource.taskmanagement.PostgresIT;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TasksE2eTest extends PostgresIT {

  @LocalServerPort int port;

  @Autowired JdbcTemplate jdbcTemplate;

  Playwright playwright;
  Browser browser;
  BrowserContext context;
  Page page;

  @BeforeEach
  void setUp() {
    jdbcTemplate.execute("TRUNCATE TABLE task");
    playwright = Playwright.create();
    browser = playwright.chromium().launch();
    context = browser.newContext();
    page = context.newPage();
    page.navigate("http://localhost:" + port);
    page.waitForLoadState(LoadState.NETWORKIDLE);
  }

  @AfterEach
  void tearDown() {
    context.close();
    browser.close();
    playwright.close();
  }

  private void createTask(String name) {
    page.fill("input[placeholder='New task...']", name);
    page.click("button[type='submit']");
    page.waitForLoadState(LoadState.NETWORKIDLE);
  }

  @Test
  void pageLoads() {
    // when / then
    assertThat(page.locator("h1")).hasText("Tasks");
  }

  @Test
  void canCreateTask() {
    // when
    createTask("Buy milk");

    // then
    assertThat(page.locator("tbody input[type='text']").first()).hasValue("Buy milk");
  }

  @Test
  void canMarkTaskAsDone() {
    // given
    createTask("Buy milk");

    // when
    page.locator("input[type='checkbox']").first().click();
    page.waitForLoadState(LoadState.NETWORKIDLE);

    // then
    assertThat(page.locator("input[type='checkbox']").first()).isChecked();
  }

  @Test
  void canDeleteTask() {
    // given
    createTask("Task to delete");

    // when
    page.onDialog(dialog -> dialog.accept());
    page.locator("button:has-text('Delete')").first().click();
    page.waitForLoadState(LoadState.NETWORKIDLE);

    // then
    assertThat(page.locator("tbody tr")).hasCount(0);
  }

  @Test
  void canRenameTask() {
    // given
    createTask("Original name");

    // when
    page.locator("tbody input[type='text']").first().fill("Renamed task");
    page.locator("tbody input[type='text']").first().blur();
    page.waitForLoadState(LoadState.NETWORKIDLE);

    // then
    assertThat(page.locator("tbody input[type='text']").first()).hasValue("Renamed task");
  }
}
