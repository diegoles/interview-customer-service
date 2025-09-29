/**
 *
 */
package com.diaz.edgar.service.customer.client.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.diaz.edgar.service.customer.client.application.service.PersistService;
import com.diaz.edgar.service.customer.client.application.service.SearchService;
import com.diaz.edgar.service.customer.client.application.usecase.DeleteLogicUseCaseImpl;
import com.diaz.edgar.service.customer.client.application.usecase.EditUseCaseImpl;
import com.diaz.edgar.service.customer.client.application.usecase.FindAllUseCaseImpl;
import com.diaz.edgar.service.customer.client.application.usecase.FindByIdUseCaseImpl;
import com.diaz.edgar.service.customer.client.application.usecase.FindByNameImpl;
import com.diaz.edgar.service.customer.client.application.usecase.SaveUseCaseImpl;
import com.diaz.edgar.service.customer.client.domain.port.out.ClientRepositoryPort;
import com.diaz.edgar.service.customer.client.infrastructure.adapter.ClientJpaRepositoryAdapter;

/**
 * @author Edgar Diaz
 */
@Configuration
public class ClientApplicationConfig {

    @Bean
    PersistService persistService(ClientRepositoryPort clientRepositoryPort) {
        return new PersistService(new SaveUseCaseImpl(clientRepositoryPort),
            new EditUseCaseImpl(clientRepositoryPort),
            new DeleteLogicUseCaseImpl(clientRepositoryPort));
    }

    @Bean
    SearchService searchService(ClientRepositoryPort clientRepositoryPort) {
        return new SearchService(new FindAllUseCaseImpl(clientRepositoryPort),
            new FindByIdUseCaseImpl(clientRepositoryPort), new FindByNameImpl(clientRepositoryPort));
    }

    @Bean
    ClientRepositoryPort clientRepositoryPort(ClientJpaRepositoryAdapter clientJpaRepositoryAdapter) {
        return clientJpaRepositoryAdapter;
    }
}
