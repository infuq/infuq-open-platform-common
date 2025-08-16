package com.infuq.open.platform.common.enums;

import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 临时
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum AppRelationBusinessTypeEnum {

    WAREHOUSE_GOODS(1, "仓库商品"),
    WAREHOUSE_OWNER_GOODS(2, "仓库货主商品"),
    WAREHOUSE(10, "仓库"),
    BRAND(60, "品牌"),
    GOODS_OWNER(30, "商家/货主"),
    CUSTOMER(40, "门店/收获人/客户"),
    SUPPLIER(50, "供应商"),
    PURCHASE_SUPPLIER(150, "采购供应商"),
    SHOP_GROUP(70, "门店分组"),
    SHOP_PROJECT(80, "门店项目"),
    GOODS_CATEGORY(90, "商品分类"),
    GOODS_UNIT(100, "商品单位"),
    LOGISTICS(110, "物流公司"),
    OPERATOR(120, "操作人"),
    WAREHOUSE_PROJECT(130, "仓库项目"),
    DEPARTMENT(140, "部门"),

    ;

    private Integer id;
    private String desc;

    /**
     *
     * @param id
     * @return 临时
     */
    public static AppRelationBusinessTypeEnum findOne(Integer id) {
        return Arrays.stream(AppRelationBusinessTypeEnum.values())
                .filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }

    /**
     *
     * @param desc
     * @return 临时
     */
    public static AppRelationBusinessTypeEnum findOne(String desc) {
        return Arrays.stream(AppRelationBusinessTypeEnum.values())
                .filter(type -> type.getDesc().equals(desc)).findAny().orElse(null);
    }

    /**
     *
     * @return 临时
     */
    public static List<GlobalSelectRspDTO> toOtherList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();

        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.SHOP_GROUP.getId()).dictLabel(AppRelationBusinessTypeEnum.SHOP_GROUP.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.SHOP_PROJECT.getId()).dictLabel(AppRelationBusinessTypeEnum.SHOP_PROJECT.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.GOODS_CATEGORY.getId()).dictLabel(AppRelationBusinessTypeEnum.GOODS_CATEGORY.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.GOODS_UNIT.getId()).dictLabel(AppRelationBusinessTypeEnum.GOODS_UNIT.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.LOGISTICS.getId()).dictLabel(AppRelationBusinessTypeEnum.LOGISTICS.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.OPERATOR.getId()).dictLabel(AppRelationBusinessTypeEnum.OPERATOR.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.WAREHOUSE_PROJECT.getId()).dictLabel(AppRelationBusinessTypeEnum.WAREHOUSE_PROJECT.getDesc()).build());
        list.add(GlobalSelectRspDTO.builder().dictValue(AppRelationBusinessTypeEnum.DEPARTMENT.getId()).dictLabel(AppRelationBusinessTypeEnum.DEPARTMENT.getDesc()).build());

        return list;
    }

    /**
     *
     * @return 临时
     */
    public static List<Integer> toOtherIdList() {
        List<Integer> otherIdList = new ArrayList<>();

        List<GlobalSelectRspDTO> otherList = toOtherList();
        otherList.forEach(v -> {
            otherIdList.add(Integer.valueOf(v.getDictValue().toString()));
        });

        return otherIdList;
    }


}
