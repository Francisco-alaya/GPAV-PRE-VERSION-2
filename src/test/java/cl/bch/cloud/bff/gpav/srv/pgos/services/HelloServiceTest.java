package cl.bch.cloud.bff.gpav.srv.pgos.services;

import cl.bch.cloud.bff.gpav.srv.pgos.dtos.MessageDTO;
import cl.bch.cloud.bff.gpav.srv.pgos.exceptions.TooManyRequestException;
import cl.bch.cloud.bff.gpav.srv.pgos.repositories.JsonPlaceHolderRepository;
import cl.bch.cloud.bff.gpav.srv.pgos.services.impl.HelloServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
public class HelloServiceTest {

    private HelloService helloService;

    @Mock
    private JsonPlaceHolderRepository jsonPlaceHolderRepository;

    @BeforeEach
    void setUp() {
        helloService = new HelloServiceImpl(jsonPlaceHolderRepository);
    }

    @Test
    public void shouldGetHelloMessage()  {
        ReflectionTestUtils.setField(helloService, "statusMessageOk", "OK");
        ReflectionTestUtils.setField(helloService, "greetingMessage", "Greetings from Spring Boot!");
        MessageDTO serviceResponse = helloService.greetings();

        assertThat(serviceResponse.status()).isEqualTo("OK");
        assertThat(serviceResponse.message()).isEqualTo("Greetings from Spring Boot!");
    }

    @Test
    public void noGreetingShouldGetError()  {
        assertThatThrownBy(() -> helloService.noGreetings())
                .isInstanceOf(TooManyRequestException.class)
                .hasMessageContaining("Too many requests");
    }


}