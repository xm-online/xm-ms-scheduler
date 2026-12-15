package com.icthh.xm.ms.scheduler.config.tenant;

import com.icthh.xm.commons.gen.model.Tenant;
import com.icthh.xm.commons.tenantendpoint.provisioner.TenantProvisioner;
import com.icthh.xm.commons.topic.service.dto.RefreshDynamicConsumersEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TenantTopicConsumersProvisioner implements TenantProvisioner {

    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public void createTenant(Tenant tenant) {
        applicationEventPublisher.publishEvent(new RefreshDynamicConsumersEvent(this, tenant.getTenantKey().toUpperCase()));
    }

    @Override
    public void manageTenant(String tenantKey, String state) {
    }

    @Override
    public void deleteTenant(String tenantKey) {
    }
}
