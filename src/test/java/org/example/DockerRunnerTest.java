package org.example;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import com.github.dockerjava.api.model.Container;
import com.github.dockerjava.core.DockerClientBuilder;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class DockerRunnerTest {

    @Test
    public void listContainers() throws IOException {
        DockerClient dockerClient = DockerClientBuilder.getInstance().build();
        List<Container> containers = dockerClient.listContainersCmd().exec();

        System.out.println("Running containers:");
        for (Container container : containers) {
            System.out.println(container.getId() + " " + String.join(", ", container.getNames()));
        }

        dockerClient.close();
    }

    // Example: method to create and start a chrome selenium node container dynamically
    //@Test
    public void startChromeNodeContainer() throws IOException, InterruptedException {
        DockerClient dockerClient = DockerClientBuilder.getInstance().build();

        dockerClient.pullImageCmd("selenium/node-chrome")
                .withTag("4.9.1")
                .start()
                .awaitCompletion();

        CreateContainerResponse container = dockerClient.createContainerCmd("selenium/node-chrome:4.9.1-20230420")
                .withName("chrome-node-" + System.currentTimeMillis())
                .withEnv(
                        "SE_EVENT_BUS_HOST=selenium-hub",
                        "SE_EVENT_BUS_PUBLISH_PORT=4442",
                        "SE_EVENT_BUS_SUBSCRIBE_PORT=4443"
                )
                .exec();

        dockerClient.startContainerCmd(container.getId()).exec();
        dockerClient.close();
    }
}
