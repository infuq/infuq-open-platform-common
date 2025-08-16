package com.infuq.open.platform.common.enums;

import cn.hutool.core.collection.CollectionUtil;
import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * 业务具体的操作类型
 */
@Getter
@AllArgsConstructor
public enum PlatformBusinessOperationTypeEnum {

    // 1.商家/货主
    OWNER_CREATE("B000-0001","货主创建", new SupportPlatform[] {  }),
    OWNER_UPDATE("B000-0002","货主编辑", new SupportPlatform[] {  }),
    OWNER_CREATE_UPDATE("B000-0003","货主创建和编辑", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 商家创建和编辑").open(1).build()
    }),


    // 2.门店/收货人
    DELIVERY_CREATE("B100-0001","收货人创建", new SupportPlatform[] {  }),
    DELIVERY_UPDATE("B100-0002","收货人编辑", new SupportPlatform[] {  }),
    DELIVERY_CREATE_UPDATE("B100-0003","收货人创建和编辑", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 门店到往来单位(客户) 创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("推送 门店创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("推送 门店创建和编辑").open(0).build(),
            SupportPlatform.builder().platform(PlatformEnum.SHUHAI).desc("推送 门店创建和编辑").open(0).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 门店创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 门店到客户 创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 门店到客户档案 创建和编辑").open(1).order(20).build()
    }),


    // 3.商品
    ITEM_CREATE("B200-0001","商品创建", new SupportPlatform[] {  }),
    ITEM_UPDATE("B200-0002","商品编辑", new SupportPlatform[] {  }),
    ITEM_CREATE_UPDATE("B200-0003","商品创建和编辑", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 商品到存货 创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("推送 商品创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("推送 商品创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.SHUHAI).desc("推送 商品创建").open(0).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 商品创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 商品到物料 创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 商品到物料档案 创建和编辑(废弃)").open(0).order(11).build()
    }),
    WAREHOUSE_OWNER_GOODS_MODIFY("B201-0001","仓库货主商品的编辑", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 商品仓库自定义编码").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 商品到物料档案 创建和编辑").open(1).order(10).build()
    }),


    // 4.订货单
    STORE_CUSTOMER_ORDER("B300-0001","订货单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 订货单创建").open(1).build(),
    }),
    STORE_CUSTOMER_ORDER_2("B300-0002","订货单到销售出库单", new SupportPlatform[] {  }),
    STORE_CUSTOMER_ORDER_3("B300-0003","订货单到销售订单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 订货单到销售订单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 订货单到销售订单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 订货单到销售订单 创建").open(1).order(70).build()
    }),
    STORE_CUSTOMER_ORDER_4("B300-0004","订货单到销售订单的审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 订货单到销售订单 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 订货单到销售订单 审核").open(1).build()
    }),
    STORE_CUSTOMER_MERGE_ORDER("B301-0001","订货单合单到销售出库单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("推送 订货单(合单) 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("推送 订货单(合单) 创建").open(1).build(),
    }),
    STORE_CUSTOMER_ORDER_OUT("B302-0001","订货单出库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 订货单出库").open(0).build(),
    }),
    STORE_CUSTOMER_ORDER_FINISH("B303-0001","订货单完结", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 订货单完结").open(1).build(),
    }),
    STORE_CUSTOMER_ORDER_OUT_CONFIRM("B304-0001","订货单出库确认", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("接收 订货单实发确认").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("接收 订货单实发确认").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 将DW单分单后出库并发货").open(0).build(),
    }),




    // 5.退货单
    STORE_RETURN_ORDER("B400-0001","退货单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 订货退货单创建").open(1).build(),
    }),
    STORE_RETURN_ORDER_2("B400-0002","退货单到销售出库退货单", new SupportPlatform[] {  }),
    STORE_RETURN_ORDER_3("B400-0003","退货单到销售退货单", new SupportPlatform[] {  }),
    STORE_RETURN_ORDER_5("B400-0004","退货单到销售退货单的审核", new SupportPlatform[] {  }),
    STORE_RETURN_ORDER_4("B400-0005","退货单到退货入库单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("推送 订货退货单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("推送 订货退货单 创建").open(1).build(),
    }),
    STORE_RETURN_REFUND_2("B401-0001","退货退款处理之后的销售退货单到销售退货单(不区分空退和实退)", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 (OMS)退货单到销售订单(红字) 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 订货退货处理实退").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 (OMS)退货单到销售订单(红字) 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 (OMS)退货单到销售退货单 创建").open(1).order(90).build()
    }),
//    STORE_RETURN_REFUND_KT("B407-0001","退货退款处理之后的销售退货单到销售退货单(空退场景)", new SupportPlatform[] {
//    }),
//    STORE_RETURN_REFUND_ST("B408-0001","退货退款处理之后的销售退货单到销售退货单(实退场景)", new SupportPlatform[] {
//            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 (OMS)退货单实退到销售退货单 创建").open(1).order(90).build()
//    }),
    STORE_RETURN_REFUND_3("B401-0002","退货退款处理之后的销售退货单到销售退货单的审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 (OMS)退货单到销售订单(红字) 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 (OMS)退货单到销售订单(红字) 审核").open(1).build()
    }),

    STORE_RETURN_ORDER_IN("B402-0001","退货单入库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("接收 订货退货单确认").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("接收 订货退货单确认").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 退货单入库").open(0).build(),
    }),
    STORE_RETURN_ORDER_FINISH("B403-0001","退货单完结", new SupportPlatform[] {  }),
    STORE_RETURN_REFUND_4("B404-0001","订货退货单处理", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 订货退货单处理").open(0).build(),
    }),
    STORE_RETURN_REFUND_5("B405-0001","订货退货单完结", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 订货退货完结").open(1).build(),
    }),
    STORE_RETURN_ORDER_CONFIRM("B406-0001","退货单处理完成", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 订货退货单确认").open(1).build(),
    }),





    // 6.销售出库单


    // 7.销售退货入库单
    STORE_RETURN_IN_2("B700-0001","销售退货入库单", new SupportPlatform[] {  }),
    STORE_RETURN_IN_3("B700-0002","销售退货入库单的审核", new SupportPlatform[] {  }),
    STORE_RETURN_IN_REFUND_2("B701-0001","退货退款处理之后的销售退货入库单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 (OMS)退货入库单到销售出库单(红字) 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 (OMS)退货入库单到销售退货单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 (OMS)退货入库单到销售出库单(负数) 创建").open(1).order(100).build()
    }),
    STORE_RETURN_IN_REFUND_3("B701-0002","退货退款处理之后的销售退货入库单的审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 (OMS)退货入库单到销售出库单(红字) 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 (OMS)退货入库单到销售退货单 审核").open(1).build()
    }),


    // 8.采购单
    PURCHASE_ORDER_CREATE_SYNC("B900-0001","采购单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("接收 采购单审核到采购单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("推送 采购单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("推送 采购单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 采购单到采购订单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 采购单到采购订单 创建").open(1).order(40).build(),
    }),
    // 之所以出现 PURCHASE_ORDER_CREATE_SYNC_3 和 PURCHASE_ORDER_CREATE_SYNC_4 两个WMS3提供的采购单创建, 正常情况下只需要提供一个即可. 但是 PURCHASE_ORDER_CREATE_SYNC_3 的逻辑代码不通用, 也不想再改它了, 因此才出现了 PURCHASE_ORDER_CREATE_SYNC_4
    PURCHASE_ORDER_CREATE_SYNC_3("B900-0003","采购单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采购单创建").open(0).build(),
    }),
    PURCHASE_ORDER_CREATE_SYNC_4("B900-0004","采购单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采购单创建").open(1).build(),
    }),
    PURCHASE_ORDER_CREATE_SYNC_2("B900-0002","采购单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 采购单到采购订单 审核").open(1).build()
    }),
    PURCHASE_ORDER_CREATE_SYNC_5("B903-0001","采退出库处理之后的采购单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 采退出库处理之后的采购单到关闭采购订单商品行 创建").open(1).order(42).build(),
    }),


    PURCHASE_ORDER_DELETE_SYNC("B901-0001","采购单删除", new SupportPlatform[] {  }),
    PURCHASE_ORDER_DELETE("B901-0001","采购单删除", new SupportPlatform[] {  }),
    PURCHASE_ORDER_AUDIT("B902-0001","采购单审核", new SupportPlatform[] {  }),
    STORE_PURCHASE_FINISH("B2000-0001","采购单完结", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采购单完结").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 采购单整单关闭").open(1).order(41).build(),
    }),


    // 9.采退单
    PURCHASE_RETURN_ORDER_CREATE_SYNC("B1000-0001","采退单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("推送 采购退货单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("推送 采购退货单 创建").open(1).build(),
    }),
    PURCHASE_RETURN_CREATE("B1000-0001","采退单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("接收 采购入库单(红字)创建到采退单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采购退货单 创建").open(0).build(),
    }),
    PURCHASE_RETURN_CREATE_2("B1000-0002","采退单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采购退货单 创建").open(1).build(),
    }),
    PURCHASE_RETURN_AUDIT("B1001-0001","采退单审核", new SupportPlatform[] {  }),
    PURCHASE_RETURN_DELETE("B1002-0001","采退单删除", new SupportPlatform[] {  }),
    RETURN_PURCHASE_FINISH("B2100-0001","采退单完结", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采退单完结").open(1).build(),
    }),


    // 10.采购入库单
    //STORE_STORAGE_IN("PI-0001", "","入库单(PI-0001)"),
    PURCHASE_STORAGE_IN_ORDER_THIRD_SYNC("B1100-0001","采购入库单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 采购入库单到采购入库单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 采购入库单到采购入库单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 采购入库单到采购入库单 创建").open(1).order(50).build()
    }),
    PURCHASE_STORAGE_IN_ORDER_THIRD_AUDIT("B1100-0002","采购入库单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 采购入库单到采购入库单 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 采购入库单到采购入库单 审核").open(1).build()
    }),
    PURCHASE_STORAGE_IN_ORDER_CONFIRM("B1101-0001","采购入库单确认", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("接收 采购单入库确认").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("接收 采购单入库确认").open(1).build(),
    }),
    PURCHASE_STORAGE_IN_ORDER_SYNC("B1102-0001","采购入库单创建并入库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("接收 采购入库单到采购入库单 创建并入库").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采购入库单创建并入库").open(0).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("获取 采购入库单到采购入库单 创建并入库").open(1).build()
    }),
    PURCHASE_STORAGE_IN_ORDER_SYNCv2("B1100-0001","基于采购单创建入库单并入库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 基于采购单创建入库单并入库").open(0).build(),
    }),
    PURCHASE_STORAGE_IN_ORDER_SYNCv3("B1100-0002","基于采购单创建入库单并入库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 基于采购单创建入库单并入库").open(1).build(),
    }),
    STORE_STORAGE_IN_UPDATE_SYNC("B2600-0001","入库单更新", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 入库单更新").open(1).build(),
    }),

    // 11.采退出库单
    PURCHASE_RETURN_STORAGE_OUT_ORDER_SYNCv3("B1200-0003","基于采退单创建出库单并出库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 基于采退单创建出库单并出库").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 采退出库单到采购入库单(负数) 创建").open(1).order(60).build()
    }),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_CONFIRM("B1201-0001","采退出库单确认", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.JUEPEI).desc("接收 采购退货单出库确认").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.QIMEN).desc("接收 采购退货单出库确认").open(1).build(),
    }),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_SYNC("B1202-0001","采退出库单创建并出库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("接收 采购入库单(红字)审核到出库单 创建并出库").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 采退出库单创建并出库").open(0).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("获取 采购退料单到采退出库单 创建并出库").open(1).build()
    }),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_SYNCv2("B1203-0001","基于采退单创建出库单并出库", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 基于采退单创建出库单并出库").open(0).build(),
    }),

    PURCHASE_RETURN_STORAGE_OUT_ORDER_CREATE("B1204-0001","采退出库单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 采退出库单到采购退料单 创建").open(1).build()
    }),
    PURCHASE_RETURN_STORAGE_OUT_ORDER_AUDIT("B1204-0002","采退出库单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 采退出库单到采购退料单 审核").open(1).build()
    }),

    // 12.发货单
    STORE_CUSTOMER_ORDER_SEND_CONFIRM("B1300-0001","", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 订货单实发确认").open(1).build(),
    }),
    SEND_ORDER_SYNC_SALES_STORAGE("B1300-0002","发货单到销售出库单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 发货单到销售出库单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 发货单到销售出库单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 发货单到销售出库单 创建").open(1).order(80).build()
    }),
    AUDIT_SALES_STORAGE("B1300-0003","发货单到销售出库单的审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 发货单到销售出库单 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 发货单到销售出库单 审核").open(1).build()
    }),
    STORE_SEND_ORDER_TMS_INFO("B1301-0001","发货信息", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 订货发货单发货信息").open(1).build(),
    }),





    // 13.调拨单
    ALLOCATE_ORDER_CREATE("B1400-0001","调拨单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 调拨单到调拨单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 调拨单到调拨单 创建").open(1).build()

    }),
    ALLOCATE_ORDER_EXAMINE("B1400-0002","调拨单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 调拨单到调拨单 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 调拨单到调拨单 审核").open(1).build()

    }),


    // 14.盘点单
    CHECK_ORDER_CREATE("B1500-0001","盘点单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 盘点单到盘点单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 盘点单到盘点单 创建").open(1).build()

    }),
    CHECK_ORDER_EXAMINE("B1500-0002","盘点单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 盘点单到盘点单 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 盘点单到盘点单 审核").open(1).build()

    }),
    STORE_STORAGE_CHECK("B1501-0001","盘点单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 盘点单").open(0).build(),
    }),
    CHECK_ORDER_CREATE_3("B1503-0001","盘盈入库单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 盘盈入库单到其他入库单 创建").open(1).order(140).build()
    }),
    CHECK_ORDER_CREATE_4("B1504-0001","盘亏出库单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 盘亏出库单到其他出库单 创建").open(1).order(150).build()
    }),


    // 15.报损单
    DAMAGED_ORDER_CREATE("B1600-0001","报损单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 报损单到其他出库单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 报损单到其他出库单 创建").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 报损单到其他出库单 创建").open(1).order(130).build()

    }),
    DAMAGED_ORDER_EXAMINE("B1600-0002","报损单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.CHANJET).desc("推送 报损单到其他出库单 审核").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 报损单到其他出库单 审核").open(1).build()

    }),

    // 16.库存
    OTHER_STORAGE_OUT_CREATE("B1700-0001","其他出库单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 其他出库单到其他出库单 创建").open(1).build()
    }),
    OTHER_STORAGE_OUT_AUDIT("B1700-0002","其他出库单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 其他出库单到其他出库单 审核").open(1).build()
    }),
    OTHER_STORAGE_IN_CREATE("B1701-0001","其他入库单创建", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 其他入库单到其他入库单 创建").open(1).build()
    }),
    OTHER_STORAGE_IN_AUDIT("B1701-0002","其他入库单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.KINGDEE).desc("推送 其他入库单到其他入库单 审核").open(1).build()
    }),
//    OTHER_ALLOCATION_IN_CREATE("B2400-0001","其他调拨入库单", new SupportPlatform[] {
//            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 其他调拨入库单到其他入库单 创建").open(1).order(160).build()
//    }),
//    OTHER_ALLOCATION_OUT_CREATE("B2500-0001","其他调拨出库单", new SupportPlatform[] {
//            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 其他调拨出库单到其他出库单 创建").open(1).order(170).build()
//    }),

    STORE_TRANSFER_FINISH_CREATE("B2500-0001","转换单完成", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 转换单完成到转库单 创建").open(1).order(170).build()
    }),
    STORE_TRANSFER_FINISH_AUDIT("B2500-0002","转换单完成", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 转换单完成到转库单 审核").open(1).order(171).build()
    }),


    STOCK_SYNC("B1702-0001","库存", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 库存同步").open(1).build()
    }),
    IN_ORDER("B1703-0001","入库单据", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("接收 入库单据").open(1).build()
    }),

    // 17.供应商
    SUPPLIER_SYNC("B1800-0001","供应商", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 供应商创建和编辑").open(1).build(),
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 供应商到供应商档案 创建和编辑").open(1).order(30).build()
    }),
    SUPPLIER_GOODS_SYNC("B1900-0001","供应商商品", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.WMS3).desc("推送 供应商定价商品信息").open(1).build()
    }),



    // 18.收款单
    RECEIPT_ORDER("B2200-0001","收款单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 收款单到收款单 创建").open(1).order(110).build()
    }),
    RECEIPT_ORDER_AUDIT("B2200-0002","收款单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 收款单到收款单 审核").open(1).order(111).build()
    }),
    RECEIPT_RETURN_ORDER("B2300-0001","收款退款单", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 收款退款单到收款退款单 创建").open(1).order(120).build()
    }),
    RECEIPT_RETURN_ORDER_AUDIT("B2300-0002","收款退款单审核", new SupportPlatform[] {
            SupportPlatform.builder().platform(PlatformEnum.YONYOU).desc("推送 收款退款单到收款退款单 审核").open(1).order(121).build()
    }),



    // 以下准备弃用

//    @Deprecated
//    PURCHASE_RETURN_AND_STORAGE_OUT_ORDER("B1000-0001","采购退货单和采退出库单", new SupportPlatform[] {  }),
//    @Deprecated
//    PURCHASE_STORAGE_IN_ORDER_CREATE("6","采购入库单创建", new SupportPlatform[] {  }),
//    @Deprecated
//    PURCHASE_STORAGE_IN_ORDER_AUDIT("7","采购入库单审核", new SupportPlatform[] {  }),
//    @Deprecated
//    PURCHASE_STORAGE_IN_ORDER_DELETE("8","采购入库单删除", new SupportPlatform[] {  }),
//    @Deprecated
//    PURCHASE_RETURN_STORAGE_OUT_ORDER_CREATE("12","采退出库单创建", new SupportPlatform[] {  }),
//    @Deprecated
//    PURCHASE_RETURN_STORAGE_OUT_ORDER_AUDIT("13","采退出库单审核", new SupportPlatform[] {  }),
//    @Deprecated
//    PURCHASE_RETURN_STORAGE_OUT_ORDER_DELETE("14","采退出库单删除", new SupportPlatform[] {  })


    ;



    //@Deprecated
    //private final String code;
    private final String newCode;
    private final String desc;
    // 提供该服务的平台
    private final SupportPlatform[] supportPlatforms;


    public static PlatformBusinessOperationTypeEnum findOne(String code) {
        return Arrays.stream(PlatformBusinessOperationTypeEnum.values()).filter(type -> type.newCode.equals(code)).findAny().orElse(null);
    }

//
//    @Deprecated
//    public static List<GlobalSelectRspDTO> toList() {
//        List<GlobalSelectRspDTO> list = new ArrayList<>();
//        for (PlatformBusinessOperationTypeEnum e : PlatformBusinessOperationTypeEnum.values()) {
//            list.add(GlobalSelectRspDTO.builder().dictValue(e.code).dictLabel(e.getDesc()).build());
//        }
//        return list;
//    }


    /**
     * 提供前端展示
     * 返回与该平台相关的业务
     *
     */
    public static List<GlobalSelectRspDTO> toViewList(PlatformEnum platform) {
        List<GlobalSelectRspDTO> orderList = new ArrayList<>();
        List<GlobalSelectRspDTO> noOrderlist = new ArrayList<>();

        // 遍历所有业务
        for (PlatformBusinessOperationTypeEnum e : PlatformBusinessOperationTypeEnum.values()) {

            // 支持该业务的平台
            SupportPlatform[] supportPlatforms = e.getSupportPlatforms();
            for (SupportPlatform v : supportPlatforms) {
                PlatformEnum _platform = v.platform;
                if (_platform.getCode().equals(platform.getCode()) && v.open == 1) {
                    if (v.order > 0) {
                        orderList.add(GlobalSelectRspDTO.builder().dictValue(e.newCode).dictLabel(v.desc).order(v.order).build());
                    } else {
                        noOrderlist.add(GlobalSelectRspDTO.builder().dictValue(e.newCode).dictLabel(v.desc).build());
                    }
                }
            }
        }

        if (CollectionUtil.isNotEmpty(orderList)) {
            orderList.sort(new Comparator<GlobalSelectRspDTO>() {
                @Override
                public int compare(GlobalSelectRspDTO o1, GlobalSelectRspDTO o2) {
                    return o1.getOrder() - o2.getOrder();
                }
            });
        }
        if (CollectionUtil.isNotEmpty(noOrderlist)) {
            orderList.addAll(noOrderlist);
        }

        return orderList;
    }


    /**
     * 编码在平台对应的描述信息
     *
     */
    public static String findDesc(PlatformEnum platform, String newCode) {

        // 遍历所有业务
        for (PlatformBusinessOperationTypeEnum e : PlatformBusinessOperationTypeEnum.values()) {

            // 支持该业务的平台
            SupportPlatform[] supportPlatforms = e.getSupportPlatforms();
            for (SupportPlatform v : supportPlatforms) {
                PlatformEnum _platform = v.platform;

                if (_platform.getCode().equals(platform.getCode()) && v.open == 1 && newCode.equals(e.getNewCode())) {
                    return v.desc;
                }
            }
        }
        return null;
    }


    @Builder
    public static class SupportPlatform {
        private PlatformEnum platform;
        private String desc;
        // 是否打开该业务
        // 1: 打开 0:关闭
        private Integer open;
        // 排序
        private int order;
    }

    
}
