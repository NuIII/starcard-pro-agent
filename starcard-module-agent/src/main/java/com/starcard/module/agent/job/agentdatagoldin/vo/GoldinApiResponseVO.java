package com.starcard.module.agent.job.agentdatagoldin.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

/**
 * Goldin API 响应结果 DTO
 */
@Data
public class GoldinApiResponseVO {

    private SearchalgoliaDTO searchalgolia;

    @Data
    public static class SearchalgoliaDTO {
        private List<LotDTO> lots;
        private Integer total;
    }

    @Data
    public static class LotDTO {
        @JsonProperty("lot_id")
        private String lotId;

        private String title;

        @JsonProperty("current_price")
        private BigDecimal currentPrice;

        @JsonProperty("buyer_premium")
        private Integer buyerPremium;

        @JsonProperty("auction_id")
        private String auctionId;

        @JsonProperty("auction_type")
        private String auctionType;

        @JsonProperty("company_id")
        private String companyId;

        @JsonProperty("end_timestamp")
        private String endTimestamp;

        @JsonProperty("lot_number")
        private Integer lotNumber;

        @JsonProperty("meta_slug")
        private String metaSlug;

        @JsonProperty("min_bid_price")
        private BigDecimal minBidPrice;

        @JsonProperty("number_of_bids")
        private Integer numberOfBids;

        @JsonProperty("primary_image_name")
        private String primaryImageName;

        @JsonProperty("reserve_amount")
        private BigDecimal reserveAmount;

        @JsonProperty("start_timestamp")
        private String startTimestamp;

        private String status;
    }
}
