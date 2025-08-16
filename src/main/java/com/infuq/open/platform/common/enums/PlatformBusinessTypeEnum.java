package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务类型
 * 与 PlatformBusinessOperationTypeEnum 紧密联系
 *
 * @author infuq
 *
 */
@Getter
@AllArgsConstructor
public enum PlatformBusinessTypeEnum {

    //
    DELIVERY_SYNC("B100-","收货人"),
    ITEM_SYNC("B200-","商品"),
    WAREHOUSE_OWNER_GOODS_MODIFY("B201-","仓库货主商品的编辑"),

    // 订货单
    SHOP_ORDER("B300-","订货单"),
    SHOP_MERGE_ORDER("B301-","订货单合单"),
    SHOP_ORDER_OUT("B302-","订货单出库"),
    SHOP_ORDER_FINISH("B303-","订货单完结"),
    SHOP_ORDER_OUT_CONFIRM("B304-","订货单出库确认"),

    // 退货单
    STORE_RETURN_ORDER_SYNC("B400-","销售退货单"),
    STORE_RETURN_REFUND("B401-","退货退款处理之后的销售退货单"),
    //STORE_RETURN_REFUND_KT("B407-","退货退款处理之后的销售退货单(空退场景)"),// 将 B401 场景进行了细化
    //STORE_RETURN_REFUND_ST("B408-","退货退款处理之后的销售退货单(实退场景)"),// 将 B401 场景进行了细化
    STORE_RETURN_IN("B402-","退货单入库"),
    STORE_RETURN_FINISH("B403-","退货单完结"),


    // 销售出库单
    STORE_STORAGE_OUR_ORDER_SYNC("B600-","销售出库单"),

    // 退货入库单
    STORE_RETURN_IN_SYNC("B700-","销售退货入库单"),
    STORE_RETURN_IN_REFUND("B701-","退货退款处理之后的销售退货入库单"),


    // 采购单
    PURCHASE_ORDER_SYNC("B900-","采购单"),
    PURCHASE_ORDER_DELETE("B901-","采购单删除"),
    PURCHASE_ORDER_AUDIT("B902-","采购单审核"),
    PURCHASE_ORDER_AFTER_RETURN_OUT("B903-","采退出库处理之后的采购单"),
    STORE_PURCHASE_FINISH("B2000-","采购单完结"),

    // 采退单
    PURCHASE_RETURN_ORDER_SYNC("B1000-","采购退货单"),
    PURCHASE_RETURN_ORDER_AUDIT("B1001-","采退单审核"),
    PURCHASE_RETURN_ORDER_DELETE("B1002-","采退单删除"),
    RETURN_PURCHASE_FINISH("B2100-","采退单完结"),


    // 采购入库单
    STORE_STORAGE_IN_ORDER_SYNC("B1100-","采购入库单"),
    PURCHASE_STORAGE_IN_ORDER_CONFIRM("B1101-","采购入库单确认"),
    STORE_STORAGE_IN_UPDATE_SYNC("B2600-","入库单更新"),

    // 采退出库单
    STORE_PURCHASE_IN_SYNC("B1200-","采退出库单"),
    STORE_PURCHASE_OUT_CONFIRM("B1201-","采退出库单确认"),

    // 发货单
    SEND_ORDER_SYNC("B1300-","发货单"),

    // 调拨单
    ALLOCATE_ORDER_SYNC("B1400-","调拨单"),

    // 盘点单
    CHECK_ORDER("B1500-","盘点单"),
    CHECK_ORDER_3("B1503-","盘盈入库单"),
    CHECK_ORDER_4("B1504-","盘亏出库单"),

    // 报损单
    DAMAGED_ORDER("B1600-","报损单"),

    // 其他
    OTHER_STORAGE_OUT("B1700-","其他出库单"),
    OTHER_STORAGE_IN("B1701-","其他入库单"),
    //OTHER_ALLOCATION_IN("B2400-","其他调拨入库单"),
    //OTHER_ALLOCATION_OUT("B2500-","其他调拨出库单"),
    STORE_TRANSFER_FINISH("B2500-","转换单完成"),

    // 库存
    STOCK_SYNC("B1702-","库存同步"),
    IN_ORDER("B1703-","入库单据"),


    // 供应商
    SUPPLIER("B1800-","供应商"),
    SUPPLIER_GOODS("B1900-","供应商商品"),


    RECEIPT_ORDER("B2200-","收款单"),
    RECEIPT_RETURN_ORDER("B2300-","收款退款单"),

    ;


    //@Deprecated
    //private String prefix;
    private String newPrefix;
    private String desc;


}
