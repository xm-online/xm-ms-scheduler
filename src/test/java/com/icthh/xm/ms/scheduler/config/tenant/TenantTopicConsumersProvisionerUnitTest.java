package com.icthh.xm.ms.scheduler.config.tenant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import com.icthh.xm.commons.gen.model.Tenant;
import com.icthh.xm.commons.topic.service.dto.RefreshDynamicConsumersEvent;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;

public class TenantTopicConsumersProvisionerUnitTest {

    @Test
    public void testCreateTenantRefreshesConsumersOfNewTenant() {
        ApplicationEventPublisher publisher = mock(ApplicationEventPublisher.class);

        new TenantTopicConsumersProvisioner(publisher).createTenant(new Tenant().tenantKey("newtenant"));

        ArgumentCaptor<RefreshDynamicConsumersEvent> event = ArgumentCaptor.forClass(RefreshDynamicConsumersEvent.class);
        verify(publisher).publishEvent(event.capture());
        assertEquals("NEWTENANT", event.getValue().getTenantKey());
    }
}
