package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 接收类型
 *
 * @author infuq
 *
 */
@Getter
@AllArgsConstructor
public enum PlatformReceiveTypeEnum {

    // 仅限OMS和WMS将数据同步到对接平台使用
    GOODS_OWNER(1, "B000-","商家/货主", 0),
    SHOP_INFO(2, "B100-","门店/收获人", 0),
    GOODS_INFO(3, "B200-","商品", 0),
    WAREHOUSE_OWNER_GOODS_MODIFY(201, "B201-","仓库货主商品的编辑", 0),
    SHOP_ORDER(4, "B300-","订货单", 0),
    SHOP_MERGE_ORDER(100, "B301-","订货单合单", 0),
    SHOP_ORDER_FINISH(303, "B303-","订货单完结", 0),
    RETURN_ORDER(5, "B400-","退货单", 0),
    RETURN_ORDER_FINISH(55, "B405-","退货单完结", 0),
    RETURN_ORDER_HANDLE(54, "B406-","退货单处理完成", 0),
    RETURN_ORDER_REFUND(50, "B401-","退款金额处理完成的退货单", 0),
//    RETURN_ORDER_REFUND_KT(407, "B407-","退款金额处理完成的退货单(空退场景)", 0), // 将 B401 场景进行了细化
//    RETURN_ORDER_REFUND_ST(408, "B408-","退款金额处理完成的退货单(实退场景)", 0), // 将 B401 场景进行了细化
    PURCHASE_ORDER(6, "B900-","采购单", 0),
    PURCHASE_ORDER_AFTER_RETURN_OUT(903, "B903-","采退出库处理之后的采购单", 0),
    PURCHASE_ORDER_DELETE_2(901, "B901-","采购单删除", 0),
    PURCHASE_REFUND(7, "B1000-","采退单", 0),
    ALLOCATE_ORDER(8,"B1400-","调拨单", 0),
    CHECK_ORDER(9,"B1500-","盘点单", 0),
    CHECK_ORDER_3(1503,"B1503-","盘盈入库单", 0),
    CHECK_ORDER_4(1504,"B1504-","盘亏出库单", 0),
    DAMAGED_ORDER(10,"B1600-","报损单", 0),
    SEND_ORDER(11, "B1300-","发货单", 0),
    SEND_ORDER_TMS_INFO(211, "B1301-","发货单发货信息", 0),
    STORE_STORAGE_IN(46, "B1100-","采购入库单", 0),
    STORE_STORAGE_IN_UPDATE(2600, "B2600-","入库单更新", 0),
    STORE_PURCHASE_OUT(49, "B1200-","采退出库单", 0),
    STORE_CUSTOMER_OUT(52, "B600-","销售出库单", 0),
    STORE_RETURN_IN(53, "B700-","销退入库单", 0),
    STORE_RETURN_IN_REFUND(51, "B701-","退款金额处理完成的销退入库单", 0),
    OTHER_STORAGE_OUT(58, "B1700-","其他出库单", 0),
    OTHER_STORAGE_IN(59, "B1701-","其他入库单", 0),
    //OTHER_ALLOCATION_IN(2400, "B2400-","其他调拨入库单", 0),
    //OTHER_ALLOCATION_OUT(2500, "B2500-","其他调拨出库单", 0),
    STORE_PURCHASE_FINISH(2000, "B2000-","采购单完结", 0),
    RETURN_PURCHASE_FINISH(2100, "B2100-","采退单完结", 0),
    STOCK_SYNC(56, "B1702-","库存同步", 0),
    IN_ORDER(57, "B1703-","入库单据", 0),
    SUPPLIER(60, "B1800-","供应商", 0),
    SUPPLIER_GOODS(61, "B1900-","供应商商品", 0),
    RECEIPT_ORDER(2200, "B2200-","收款单", 0),
    RECEIPT_RETURN_ORDER(2300, "B2300-","收款退款单", 0),
    STORE_TRANSFER_FINISH(2500, "B2500-","转换单完成", 0),



    // 仅限第三方(畅捷通,绝配,蜀海,WMS...)回调时使用
    CUSTOMER_ORDER_STORAGE_OUT_AUDIT(12,"","销售出库单审核", 1),
    CUSTOMER_ORDER_STORAGE_OUT_DELETE(13,"","销售出库单删除", 1),
    CUSTOMER_ORDER_STORAGE_OUT_CONFIRM(101, "","销售出库单发货确认", 1),
    RETURN_ORDER_AUDIT(14,"","销货退货单审核", 1),
    RETURN_ORDER_DELETE(15,"","销货退货单删除", 1),
    PURCHASE_STORAGE_IN_ORDER_CREATE(16, "","采购入库单创建", 1),
    PURCHASE_STORAGE_IN_ORDER_AUDIT( 17, "","采购入库单审核", 1),
    PURCHASE_STORAGE_IN_ORDER_DELETE(18, "","采购入库单删除", 1),
    PURCHASE_STORAGE_IN_ORDER_CONFIRM(301, "","采购入库单确认", 1),
    //PURCHASE_RETURN_STORAGE_OUT_ORDER_CREATE(19, "B1200-","采退出库单创建", 1),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_AUDIT( 20, "","采退出库单审核", 1),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_DELETE(21, "","采退出库单删除", 1),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_CONFIRM(302, "","采退出库单确认", 1),
    STOCK_QUERY(22, "","三方库存同步", 1),
    GOODS_AUDIT(23, "","商品审核", 1),
    SHOP_AUDIT(24, "","门店审核", 1),
    CUSTOMER_ORDER_CREATE(25, "","订货单创建回调", 1),
    CUSTOMER_ORDER_REAL_SEND(26, "","订货单实发数量回调", 1),
    RETURN_ORDER_REAL_RECV(27, "","退货单实收数量回调", 1),
    PURCHASE_ORDER_STOCKINT_CALLBACK(28, "","采购单推送入库数量回调", 1),
    PURCHASE_REFUND_STOCKOUT_CALLBACK(29, "","采退单推送出库数量回调", 1),
    STORE_CUSTOMER_ORDER_OUT(35, "","销售单出库", 1),
    STORE_CUSTOMER_ORDER_FINISH(36, "","销售单完结", 1),
    STORE_RETURN_ORDER_IN(37, "","退货单入库", 1),
    STORE_RETURN_ORDER_FINISH(38, "","退货单完结", 1),
    PURCHASE_ORDER_CREATE(39, "","采购单创建", 1),
    PURCHASE_ORDER_AUDIT( 40, "","采购单审核", 1),
    PURCHASE_ORDER_DELETE(41, "","采购单删除", 1),
    PURCHASE_RETURN_CREATE(42, "","采退单创建", 1),
    PURCHASE_RETURN_AUDIT( 43, "","采购单审核", 1),
    PURCHASE_RETURN_DELETE(44, "","采购单删除", 1),
    PURCHASE_RETURN_AND_STORAGE_OUT_ORDER(45, "","采购退货单和采退出库单", 1),
    PURCHASE_STORAGE_IN_ORDER_SYNC(47, "","采购入库单创建并入库", 1),
    PURCHASE_STORAGE_OUT_ORDER_SYNC(48, "","采退出库单创建并出库", 1),
    GOODS_OWNER_CREATE(3000, "","货主创建完成", 1),
    SHOP_CREATE(3001, "","门店创建完成", 1),
    GOODS_CREATE(3002, "","商品创建完成", 1),
    WAREHOUSE_OWNER_GOODS_CODE_MODIFY(3003, "","仓库货主商品的自定义商品编码修改", 1),
    STORE_SEND_ORDER(3004, "","发货单完成", 1),
    STORE_SEND_TMS_INFO(3005, "","发货单发货信息", 1),
    STORE_RETURN_HANDLE(3006, "","退货单完成", 1),
    STOCK_CHANGE(3007, "","库存变化", 1),
    IN_STORAGE_ORDER(3008, "","入库单据", 1),
    PURCHASE_IN_STORAGE_QUERY(3009, "","采购入库单查询", 1),
    SUPPLIER_CREATE(3010, "","供应商创建完成", 1),
    SUPPLIER_GOODS_FINISH(3011, "","供应商商品完成", 1),



    // 对外接口使用
    EXTERNAL_INTERFACE(200,"","对外接口调用", -1);







    private Integer id;
    private String newPrefix;
    private String desc;
    // 1: 回调  0:推送
    private Integer callback;

    /**
     *
     * @param id
     * @return 临时
     */
    public static PlatformReceiveTypeEnum findOne(Integer id) {
        return Arrays.stream(PlatformReceiveTypeEnum.values()).filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }


}
