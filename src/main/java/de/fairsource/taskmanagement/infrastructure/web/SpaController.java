package de.fairsource.taskmanagement.infrastructure.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class SpaController {

  @GetMapping("/{path:[^\\.]*}")
  public String forward() {
    return "forward:/index.html";
  }
}
