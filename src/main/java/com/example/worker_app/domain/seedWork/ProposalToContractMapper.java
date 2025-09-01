package com.example.worker_app.domain.seedWork;

import com.example.worker_app.domain.aggregates.ProposalNotification;
import com.example.worker_app.domain.aggregates.sign.ClientModel;
import com.example.worker_app.domain.aggregates.sign.Content;
import com.example.worker_app.domain.aggregates.sign.ContractRequest;
import com.example.worker_app.domain.aggregates.sign.ItemModel;
import com.example.worker_app.domain.aggregates.sign.StatusModel;

import java.util.List;
import java.util.stream.Collectors;

public class ProposalToContractMapper {

    public static ContractRequest map(ProposalNotification notification) {
        var data = notification.Data();

        var statusModel = data.Status() == null ? null :
                new StatusModel(
                        data.Status().Id(),
                        data.Status().Description()
                );

        var clientModel = new ClientModel(
                data.Client().Id(),
                data.Client().Name(),
                data.Client().Email(),
                data.Client().Company()
        );

        var itemModels = data.Items() == null ? java.util.List.of() :
                data.Items().stream()
                        .map(item -> new ItemModel(
                                item.Id(),
                                item.ProposalId(),
                                item.Name(),
                                item.Quantity(),
                                item.UnitPrice()
                        ))
                        .collect(Collectors.toList());

        var content = new Content(
                data.Id(),
                data.StatusId(),
                data.ClientId(),
                statusModel,
                clientModel,
                (List<ItemModel>) itemModels
        );

        return new ContractRequest(content);
    }
}
