package task.management.api.gateway.taskmanagementapigateway.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("task/management")
public class Application {

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public void healthCheck() {}
}
