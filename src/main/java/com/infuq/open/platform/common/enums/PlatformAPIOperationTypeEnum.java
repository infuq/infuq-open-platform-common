package com.infuq.open.platform.common.enums;

import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 开放平台提供的能力
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum PlatformAPIOperationTypeEnum {

    STORE_CUSTOMER_ORDER_LIST("API-0001","查询订货单列表","OMS"),
    STORE_CUSTOMER_ORDER_DETAIL("API-0002","查询订货单详情","OMS"),
    STORE_CUSTOMER_ORDER_FUNDS("API-0003","查询订货单资金明细","OMS"),
    STORE_CUSTOMER_ORDER_DELIVERY_LIST("API-0004","查询订货配送单列表","OMS"),
    STORE_CUSTOMER_ORDER_DELIVERY_DETAIL("API-0005","查询订货配送单详情","OMS"),
    FINANCE_FUNDING_DETAIL("API-0006","查询资金明细","OMS"),
    AFTER_SALES_ORDER_LIST("API-0007","查询售后单列表","OMS"),
    PAYMENT_ORDER_LIST("API-0008","查询付款单列表","OMS")

    ;


    private final String code;

    private final String desc;
    // 提供该能力的平台
    private final String platform;

    /**
     *
     * @param code
     * @return 临时
     */
    public static PlatformAPIOperationTypeEnum findOne(String code) {
        return Arrays.stream(PlatformAPIOperationTypeEnum.values()).filter(type -> type.code.equals(code)).findAny().orElse(null);
    }

    /**
     *
     * @return 临时
     */
    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (PlatformAPIOperationTypeEnum e : PlatformAPIOperationTypeEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.code).dictLabel(e.getDesc()).build());
        }
        return list;
    }

    /**
     *
     * @return 临时
     */
    public static List<PlatformAPIOperationTypeEnum> toOpenList() {
        List<PlatformAPIOperationTypeEnum> list = new ArrayList<>();
        for (PlatformAPIOperationTypeEnum e : PlatformAPIOperationTypeEnum.values()) {

            if (STORE_CUSTOMER_ORDER_LIST.platform.equals(e.platform)) {
                list.add(e);
            }
        }
        return list;
    }

}
