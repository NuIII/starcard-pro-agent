package com.starcard.module.agent.service.cardparse.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.starcard.module.agent.enums.AgentCardBrandEnum;
import com.starcard.module.agent.enums.AgentCardCategoryEnum;
import com.starcard.module.agent.enums.AgentCardParallelTypeEnum;
import com.starcard.module.agent.enums.AgentCardSeriesEnum;
import lombok.Data;

/**
 * 卡牌标题解析结果 DTO
 * <p>
 * 从 eBay 商品标题中提取的 6 个核心字段
 *
 * @author 星卡
 */
@Data
public class CardTitleParseBaseResultDTO {

    /** 卡牌品类大类（如 sports；pokemon） */
    private String category;

    /** 品牌/厂商（如 Topps, Panini, Skybox, Upper Deck, Pokemon 等） */
    private String brand;

    /** 系列名（如 Prizm, Select, Dominion, Base Set 等） */
    private String series;

    /** 完整套装名称，通常包含年份+brand+series 「2023-24 Prizm」 */
    private String setName;

    /** 卡号（如 #60, 018/091, RC 等） */
    private String cardNumber;

    /** 平行卡/特殊版本类型（如 1-Base；2-Gold；3-Black Diamond；4-Silver；5-Patch；6-Jersey 等），若无则 null */
    private String parallelType = "Base";

    private Boolean isGraded;
    /**
     * 评级机构
     */
    private String grader;
    /**
     * 评分
     */
    private String grade;


    /** 以下为 code 缓存字段（transient 避免序列化） */
    private transient boolean categoryCodeResolved;
    private transient Integer categoryCodeCache;
    private transient boolean brandCodeResolved;
    private transient Integer brandCodeCache;


    /**
     * 判断是否有效卡：6 个核心字段全部有非空值
     *
     * @return true-有效；false-无效
     */
    public boolean isValid() {
        return ObjUtil.isNotNull(getCategoryCode()) && ObjUtil.isNotNull(getBrandCode())
                && StrUtil.isNotBlank(series)
                && StrUtil.isNotBlank(setName)
                && StrUtil.isNotBlank(cardNumber)
                && StrUtil.isNotBlank(parallelType);
    }

    /**
     * 获取品类编码：sports→1，pokemon→2
     */
    public Integer getCategoryCode() {
        if (!categoryCodeResolved) {
            categoryCodeCache = AgentCardCategoryEnum.getCodeByName(category);
            categoryCodeResolved = true;
        }
        return categoryCodeCache;
    }

    /**
     * 获取品牌编码
     */
    public Integer getBrandCode() {
        if (!brandCodeResolved) {
            brandCodeCache = AgentCardBrandEnum.getCodeByName(brand);
            brandCodeResolved = true;
        }
        return brandCodeCache;
    }

}
