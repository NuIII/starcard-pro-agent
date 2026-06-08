package com.starcard.module.agent.service.agentdatagoldin;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinPageReqVO;
import com.starcard.module.agent.enums.AgentCardSourceTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;

import com.starcard.module.agent.controller.app.agentsearch.vo.AppStarcardAgentDataGoldinRespVO;
import com.starcard.module.agent.dal.dataobject.agentdatagoldin.StarcardAgentDataGoldinDO;
import com.starcard.module.agent.job.agentdatagoldin.vo.GoldinApiResponseVO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.util.object.BeanUtils;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.module.agent.dal.dataobject.agentcardpricesold.StarcardAgentCardPriceSoldDO;
import com.starcard.module.agent.dal.mysql.agentcardpricesold.StarcardAgentCardPriceSoldMapper;
import com.starcard.module.agent.dal.mysql.agentdatagoldin.StarcardAgentDataGoldinMapper;
import com.starcard.module.agent.service.agentcardparse.AgentCardParseHelper;
import com.starcard.module.agent.service.agentcardpricelisting.StarcardAgentCardPriceListingService;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertList;
import static com.starcard.framework.common.util.collection.CollectionUtils.convertMap;
import static com.starcard.module.agent.enums.ErrorCodeConstants.*;

/**
 * agent所需数据（Goldin） Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
@Slf4j
public class StarcardAgentDataGoldinServiceImpl implements StarcardAgentDataGoldinService {

    @Resource
    private StarcardAgentDataGoldinMapper starcardAgentDataGoldinMapper;

    @Resource
    private RestTemplate restTemplate;

    @Resource
    private AgentCardParseHelper cardParseHelper;

    @Resource
    private StarcardAgentCardPriceListingService starcardAgentCardPriceListingService;

    @Resource
    private StarcardAgentCardPriceSoldMapper starcardAgentCardPriceSoldMapper;

    /** Goldin API 地址 */
    private static final String GOLDIN_API_URL = "https://d1wu47wucybvr3.cloudfront.net/api/lots_v2";

    /** 每页数量 */
    private static final int PAGE_SIZE = 24;

    /** 拍卖会 ID 列表 */
    private static final List<String> AUCTION_IDS = Arrays.asList(
            "201210-1508-3000-4e39dc5d-4e39-dc5d-4e39-dc5d5d65b5c1",
            "201302-2402-1000-fa055730-fa05-5730-fa05-5730713a5af6",
            "201306-1606-5800-7b5579f1-7b55-79f1-7b55-79f1428d4422",
            "201310-0308-0000-0732bb64-0732-bb64-0732-bb64bca2eeef",
            "201401-1001-1300-a0c03469-a0c0-3469-a0c0-34699a641bd5",
            "201403-3005-5500-e2df102a-e2df-102a-e2df-102a497b027e",
            "201406-1506-5800-41342e19-4134-2e19-4134-2e19c9ea7079",
            "201410-0506-5900-65f5f935-65f5-f935-65f5-f935de20c9bb",
            "201501-1106-5900-11dbb60e-11db-b60e-11db-b60ef74b5cb6",
            "201504-1206-5900-42f1dfc6-42f1-dfc6-42f1-dfc6b4428370",
            "201507-0707-2900-a27d1b0f-a27d-1b0f-a27d-1b0f5b305800",
            "201510-1806-5900-9c9b0605-9c9b-0605-9c9b-0605a6ccab82",
            "201601-1006-5700-f7f76b1b-f7f7-6b1b-f7f7-6b1b97ecfa6c",
            "201602-1505-0000-0e75c0b8-0e75-c0b8-0e75-c0b88c282503",
            "201604-0306-5900-9064bb3a-9064-bb3a-9064-bb3a135498c9",
            "201607-1006-5900-14b39312-14b3-9312-14b3-931296169101",
            "201609-0907-0000-644fd857-644f-d857-644f-d857eed91a8c",
            "201610-0907-0000-7f9f64a1-7f9f-64a1-7f9f-64a1bf14de28",
            "201611-1308-0000-a9bd5da1-a9bd-5da1-a9bd-5da16ba437c5",
            "201701-0808-0000-29371b0e-2937-1b0e-2937-1b0e2d630557",
            "201702-0208-0000-d85c5698-d85c-5698-d85c-5698077e61c5",
            "201702-2411-0000-668c960e-668c-960e-668c-960eef01a738",
            "201704-0208-0000-675c4232-675c-4232-675c-42322b5022d5",
            "201704-3007-0000-9904e2cc-9904-e2cc-9904-e2cc84115f42",
            "201707-0208-0000-5d3580a5-5d35-80a5-5d35-80a5890b16d9",
            "201710-2002-0000-9b457c7c-9b45-7c7c-9b45-7c7c864e03e8",
            "201710-1908-0000-f2d89cc6-f2d8-9cc6-f2d8-9cc642339950",
            "201711-2608-0000-f057d311-f057-d311-f057-d311e37f31c4",
            "201801-2108-0000-ff4eb0f1-ff4e-b0f1-ff4e-b0f10e66c691",
            "201803-1109-0000-1cb69320-1cb6-9320-1cb6-9320197481b2",
            "201804-0807-5900-bed2ccae-bed2-ccae-bed2-ccae75a7cdba",
            "201806-1008-0000-ef64ad30-ef64-ad30-ef64-ad30f2003ab2",
            "201807-0808-0000-7fb525a8-7fb5-25a8-7fb5-25a826fe8dae",
            "201809-0908-0000-e04f5906-e04f-5906-e04f-5906eb0d9410",
            "201809-3008-0000-03c31aab-03c3-1aab-03c3-1aabba5bd368",
            "201811-1808-0000-97a0f63e-97a0-f63e-97a0-f63e245c05db",
            "201902-0307-5700-e47ba800-e47b-a800-e47b-a800e13200bd",
            "201904-1407-5900-ef929875-ef92-9875-ef92-9875c456ee16",
            "201907-0707-5900-ea366fcb-ea36-6fcb-ea36-6fcb42d64457",
            "201909-2207-5900-ac3b9847-ac3b-9847-ac3b-98472d8215cd",
            "201911-1708-0000-00b8315d-00b8-315d-00b8-315d56ecc0ec",
            "202001-1907-5800-04827213-0482-7213-0482-7213ccf03bc1",
            "202005-2009-0000-23019f09-2301-9f09-2301-9f09cdef8436",
            "202006-2108-0000-47b0183c-47b0-183c-47b0-183c14a9413b",
            "202007-2608-5900-10cccff3-10cc-cff3-10cc-cff3b307f9b8",
            "202008-3008-0000-1fb2babc-1fb2-babc-1fb2-babcc0664143",
            "202009-2412-0000-fa988a6a-fa98-8a6a-fa98-8a6a795669ef",
            "202010-1108-0000-cdd4da72-cdd4-da72-cdd4-da729c25f394",
            "202011-2208-0000-6bdea2d5-6bde-a2d5-6bde-a2d56e73c571",
            "202012-2801-0000-c7dfc206-c7df-c206-c7df-c2062ca811e4",
            "202101-1009-3000-0b1b1a58-0b1b-1a58-0b1b-1a5828979fa9",
            "202102-0405-0000-9a6b8cf1-9a6b-8cf1-9a6b-8cf171dfa22c",
            "202102-1408-0000-d7263a52-d726-3a52-d726-3a5219947c3a",
            "202103-1107-3800-2a829c85-2a82-9c85-2a82-9c8569cce0d9",
            "202103-2209-0000-7baf026b-7baf-026b-7baf-026b0f05e1ad",
            "202104-0906-2500-6bd1c4dd-6bd1-c4dd-6bd1-c4dd2e2e0f3c",
            "202105-0208-0000-559eb76f-559e-b76f-559e-b76f70bba950",
            "202105-2802-4600-5763edf9-5763-edf9-5763-edf94aea7d78",
            "202106-1008-0000-24955e1d-2495-5e1d-2495-5e1dfee32da9",
            "202107-0107-0000-5b5eb5f3-5b5e-b5f3-5b5e-b5f3e4ce34a4",
            "202107-1808-0000-fb0d39f4-fb0d-39f4-fb0d-39f4d678d1b2",
            "202108-1609-0000-fce22270-fce2-2270-fce2-2270256be417",
            "202108-3109-0000-67d746f6-67d7-46f6-67d7-46f68f8cfe20",
            "202109-2107-0000-f370b3ed-f370-b3ed-f370-b3ed6c5c7681",
            "202110-0407-0000-aa6e7ce9-aa6e-7ce9-aa6e-7ce9801e27af",
            "202110-2014-0100-e727ca00-855d-45ea-9c50-4d218f24c6e8",
            "202110-2618-0443-4a9e11f2-a315-4a08-9e5b-9a1e0012b2aa",
            "202111-1015-5622-b71c4b49-66df-4c63-b8f4-68c72d5880f3",
            "202112-0823-2331-80432a2a-a7bc-41c3-828c-2c7ffbb9b973",
            "202111-0220-3904-a9598ffe-3c4a-40af-9c95-d001bde00429",
            "202112-1518-5259-75931b26-9cc3-4063-b297-484c803fd597",
            "202201-1014-5035-291cd833-b03e-4fbb-9a8f-9f2d1cc80ba5",
            "202201-1014-3536-e901ee03-0339-49c1-892c-3fdbd2a636df",
            "202201-2122-5310-15031987-7330-46d7-b6ad-e07bc6f9772e",
            "202111-1116-2236-a383a0c1-bb87-48cd-aead-5862cca84a26",
            "202202-0914-2229-cd759f04-16e9-4d65-88ed-8360c9d841aa",
            "202112-1021-3140-dd5e31cd-7a7a-4ad1-abcc-4b3e1463250c",
            "202202-2218-2345-94f38de8-ce2e-4d22-a6f2-be6b091bc18e",
            "202203-0323-4909-860e6b33-c915-4b6d-84de-b5eca4c28dde",
            "202202-2220-5958-bf6b8b49-5d9e-43a5-8808-6cd0db576a09",
            "202203-1415-5425-e29f61f1-5cab-485e-9719-feef7e27d952",
            "202203-1415-5505-4b4e08c6-8299-46d5-b472-d0cbc1a6c460",
            "202203-1415-5546-35cfc23b-8787-4e2a-9da0-630d96bddb50",
            "202204-1102-3404-2d6e6be4-094e-4c73-a96d-a6168288a18e",
            "202204-1113-2052-d718cc56-2a1a-4cee-9ef8-7eeda27f0a90",
            "202204-1113-2138-c3af798e-917d-417f-911d-2ab4df4983a5",
            "202204-1913-4737-0e24a5e8-4b1d-4175-b198-a292ea60332c",
            "202205-2023-2822-a85e7a09-a2b0-42eb-9644-a197d4f6b88f",
            "202205-2023-2908-26c98be5-4ff5-49b8-9645-b9ba749a17f9",
            "202205-2023-2931-f85deefc-3eff-4f30-ad31-06123bae3734",
            "202204-1321-0219-93411ccd-77b4-4aef-be8b-739468c1e314",
            "202204-1321-0235-853586a3-89e2-4065-9d6d-186c16df1cd9",
            "202206-3015-5740-a8690502-48a7-4183-b5bc-6ede15c5ae71",
            "202204-1321-0249-6e5308e1-6c7a-43bb-b09b-4f2ca2d04f80",
            "202206-2020-1131-bef2f99a-c827-4f82-b9fa-3bb4f8b0507c",
            "202204-1321-0313-841c42fc-62b0-40a9-a499-38a687f35821",
            "202206-2016-1249-50ad59ee-7760-4069-9163-92c89937ad37",
            "202207-1813-2743-4d86cd42-d451-4428-95c6-b2851291df7d",
            "202207-1813-4409-54805c11-9b86-4bcc-98ec-d5e711e12208",
            "202208-2316-4543-f5fa710e-c5a4-4c9f-a839-0c1ef7098eb4",
            "202207-0620-1429-ac90f364-d486-4342-a90c-33f0c7f4a220",
            "202208-2519-0458-6adfb122-9d99-485a-82e2-140ec575eec5",
            "202206-2016-1304-08a368b0-2e82-44e6-bb63-619bb0ec51fb",
            "202208-1120-4726-d7ec9714-b01a-4814-8588-8d0047c9a54b",
            "202208-0218-0844-de4ebf8b-e87e-4c40-ab44-2447ce07ffbe",
            "202208-1914-5653-25ccff65-f097-45fc-b7e5-8df6f3350f69",
            "202211-0712-0000-690a47e7-690a-47e7-690a-47e7c07c6eb7",
            "202209-0116-5851-5b5f57fa-a13c-4881-982d-c0a1b13e05dd",
            "202208-2913-4639-010c6337-9876-47bf-846c-915e44496833",
            "202208-2519-1524-f95e4f47-d8c2-46bb-96e8-95a60e4fc714",
            "202208-0218-1552-23d6a72f-94b4-47a5-9c5d-f70f6ef06942",
            "202211-1613-5535-34827501-11f1-48cb-b3da-f821c2a07968",
            "202208-2921-0503-8c7819f2-6385-4c60-9a52-682668b56258",
            "202208-2913-4954-578179d4-1ad6-4116-ba07-a7048024809a",
            "202209-2013-4929-eaa31938-c0aa-4635-9923-17fb8cab2895",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed495",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed496",
            "202211-0118-2040-69f63e4d-9a02-4585-87df-22d6dd66570d",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed497",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed498",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed499",
            "202302-0323-0451-f48b4085-5d9f-416a-bb02-894529cfb382",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed500",
            "202211-2222-2501-c1516e7d-9938-4c63-ac83-f4ab792e107b",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed501",
            "202211-2914-2003-56887b8f-b511-430b-b460-516a0b724529",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed502",
            "202301-2714-2244-0aebc773-aa56-476c-8250-165726a5804c",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed503",
            "202212-0117-0153-f6210e23-94fa-46c4-bbae-7d26740cfc4c",
            "202212-1310-0934-72b7bd70-dbca-4a0e-b5ae-1254ea9ed504",
            "202302-0216-2601-a6c9cb18-73cf-40dd-ace5-aa7fb7a9e1ef",
            "202302-0216-2622-1b41c1c5-d31b-459d-9a74-83a1435c7a02",
            "202302-0219-4810-2538a97b-a224-46cd-bae9-88f7fbf76ebd",
            "202301-0614-4254-0087a209-c443-4234-a60b-7df353f5176a",
            "202302-0219-5014-d85e2ebd-90eb-487d-b65d-7f4b029b4e20",
            "202303-0400-0049-31a67ea5-60f6-4ea0-b780-bd2e37112e40",
            "202303-1315-0134-be0507cd-fb2a-49cd-bfef-c8585b0fcaa0",
            "202303-0400-0143-6f760c87-aa4a-4c48-bc5d-72a3e3113725",
            "202301-1114-1802-d59c0c40-d2b1-4640-93cb-3f7be147e1a5",
            "202303-0400-0205-b8c4951e-baef-49cc-ade2-d4d8969fd3c0",
            "202303-0314-4706-9b8acce4-c8f4-4ad4-a1ec-0379e581f86a",
            "202303-0400-0229-38204f11-821c-4398-8a07-09f0813e602e",
            "202301-3016-1429-1e1838d0-1788-4095-888e-ce6c4f55f5bf",
            "202303-0400-0308-ee2be3b8-85e4-4bd5-a86e-ed54159ea2a1",
            "202302-1514-3100-97c894c8-5772-4561-bf39-7160478e8a8b",
            "202303-0400-0347-e84dd008-5f32-4d0a-8c08-57b937f6b9c4",
            "202303-1615-2625-1ac4913b-b17b-41d8-856e-00cbf9c93a52",
            "202304-2420-5908-c4552408-3551-45a1-99f2-63bf502de51e",
            "202303-0814-2107-823ee4cb-44ac-4207-b3fd-5abf767235d9",
            "202304-2420-5908-875c6abe-edf2-4c64-8ba2-497cf693f67a",
            "202301-2419-0508-54725bc3-bdd6-4439-b141-bb9abdc191ed",
            "202304-2420-5908-d9ebb518-c1d1-4baf-a3c4-43a8bf1212f2",
            "202304-2420-5909-d1ef9460-3319-43c0-8191-abbe0bef2817",
            "202303-0619-4217-f4fe54e6-1fd6-4578-b681-362ed1c3ee0d",
            "202304-2420-5909-3ca6bff7-a383-4e3c-9f9f-da21fc64c7ca",
            "202303-0814-2403-b5d92322-52e9-447f-9b08-78eb511f77fd",
            "202304-2420-5909-7dac1cf7-dddd-4d22-a4c3-c040ab644155",
            "202301-3016-1554-685ac7d5-3e85-4389-8874-0924071a436a",
            "202304-2420-5910-8ead2aa2-54ae-4cda-a3c9-f07f46ce3852",
            "202304-2420-5910-62143b50-c0f5-4ef6-9d13-635314df2b3e",
            "202306-0213-3820-f4ac1fbb-ae15-4dae-a1ad-d5b7ee0c1935",
            "202304-2420-5910-41a89562-812d-41fd-bc06-945ccaafae2b",
            "202304-2420-5911-baf223b0-104d-45e8-9e86-3e175840b266",
            "202304-2420-5911-57da5838-d582-49ff-840f-782ed7396490",
            "202301-3016-1853-018308d1-6b90-48f4-9afa-cb7f00c1efea",
            "202304-2420-5911-c00079a9-0309-44fc-854d-cefc167cce79",
            "202303-0814-2512-d973d60f-900e-41c3-986b-d20efcdc3f32",
            "202304-2420-5912-52b07038-a1c3-4888-a45b-fbce05732a61",
            "202306-1213-5315-2a6e0a14-d091-4bbb-ae0a-e9ed79a46568",
            "202304-2420-5912-7039f5b6-a3da-4363-83b3-a679970b0b7d",
            "202304-2420-5912-feaa8595-0044-4049-99c8-c399de7b9886",
            "202304-2420-5912-924cba18-28cc-4ac9-9583-7be1f061ed97",
            "202301-3016-1938-9e129e74-7460-4ed3-a05e-a851a6c48d37",
            "202304-2420-5913-314c9d8e-0fee-40aa-9db1-297bdafee3b7",
            "202306-2112-0000-fa055730-fa05-5730-fa05-5730713a5af6",
            "202304-2420-5913-32e35c1f-8c48-4531-8bf8-fa7c0dfca80f",
            "202304-2420-5913-1c3ccddf-db1e-4fb2-8760-b3be44cf963f",
            "202304-2420-5914-bc395a57-ce2f-48b1-8d15-7455e07083bf",
            "202308-0920-1210-d8dcaf9b-b09d-4a78-93ea-17af641acd71",
            "202304-2420-5914-6e81ddf7-4613-4483-b464-f1c4ee1d29ab",
            "202304-2420-5914-12015212-0103-4bf6-8a24-e58a4a8cda38",
            "202304-2420-5915-0a62dd9e-f417-44c9-a886-c0d793ba2283",
            "202310-0915-0522-680670cf-8948-458d-857d-43586d2cf428",
            "202304-2420-5915-b7ec4e1d-2ad6-4a60-bb81-fea75d0df03f",
            "202304-2420-5915-9b000c02-9512-4fdb-972f-51931e27101d",
            "202301-3016-2107-2bff5e07-76fe-429d-9b83-549dbb2f4089",
            "202304-2420-5916-07971458-271a-4dea-ac87-7b6447491b74",
            "202304-2420-5916-03498ceb-f1c9-4b17-943e-2fa9beb519ea",
            "202310-2313-4536-674bc8c3-372c-4d4a-b5c9-f40155e7ceff",
            "202304-2420-5916-bfaff37b-cf8c-41fd-b980-be76a248be69",
            "202304-2420-5917-45fa5b06-2408-4931-8b34-8e7fe21bdcf8",
            "202301-3016-2322-1345e70f-cbfd-4f9b-9036-d3cf4a75ec34",
            "202304-2420-5917-8286757a-d029-4d5b-baf4-50a46e0576c2",
            "202304-2420-5917-dacdbac4-f4af-47c4-8f0e-2f5a27552a6d",
            "202312-2016-5852-98444243-1a40-447c-970c-0f7b7c3e9820",
            "202304-2420-5918-d53a8c92-036f-4f97-bb5f-b4e3aaa78346",
            "202304-2420-5918-7c0784a8-6bb6-40ee-a688-62d1c2b50701",
            "202310-1213-2407-e5e0ac6a-f8c6-4330-9e93-b8c7ef8321fd",
            "202304-2420-5918-86da0a0f-f9bb-4773-8a52-1c3def4fa1ef",
            "202304-2420-5919-cbe44e5f-ade4-40b5-bf3c-62ca4fdafca8",
            "202401-1720-3311-4944ce8d-06b4-40e5-acb1-50e42b6d3e0a",
            "202401-2406-0000-0732bb64-0732-bb64-0732-bb64bca2eeef",
            "202312-1516-4936-69f0a08f-2e47-4a21-a06c-4780e3a7c793",
            "202401-1720-3623-bc0a7fec-c462-4b3a-90c1-9bdae47e1e11",
            "202401-1720-4011-1daf71f8-c92f-4e18-8bc6-aa8c91e819a3",
            "202401-0819-5110-f5a77ce0-ab7d-46d4-824e-96bd5b089837",
            "202401-1720-4309-561f7534-8a61-4202-9019-d6b417f54da3",
            "202401-1814-1325-397de4c0-1bc9-425c-b3b1-afe90d3c6159",
            "202401-1814-1705-b8327008-27bb-4898-9879-8db1188857ce",
            "202401-1814-3900-5ea7c493-c117-4446-8a4b-cd45cb474930",
            "202402-2014-5534-793409a0-5145-4be0-b758-dc42366fdf5d",
            "202401-1814-4342-6580708c-660c-4f12-9386-b1404b44afb9",
            "202403-1414-5431-b2e32a13-6107-48bc-8465-a9f7b85b35db",
            "202401-3117-2026-a21adf94-6034-415b-a0c3-8b819728889b",
            "202403-1517-1702-5037431b-3580-4502-aefb-9d9b6ae79c34",
            "202401-3120-2046-510cadef-27a1-4262-a471-a827525e08de",
            "202401-3121-0319-8b8ac1d4-ca92-43b9-a963-3e25f479f8a0",
            "202401-3121-1049-ad855680-33a2-454d-813e-43b7196286cd",
            "202404-0314-4043-31e716b1-3b17-4f37-aeac-d884b72b0c16",
            "202401-3121-1049-9f7abe10-7a9d-44dd-b899-49205dc9af30",
            "202401-3121-1050-7880f975-27f0-45ea-9827-6b539ff28924",
            "202401-3121-1050-7433a998-3a50-4a79-96ba-d260b1d99c96",
            "202401-3121-1050-aed4222d-7581-47ef-8564-55310f7ff493",
            "202404-0420-3737-965781de-aec0-478e-b30c-54186773a4c5",
            "202401-3121-1050-88ae5082-17b4-4227-8dd7-c27046453491",
            "202402-1318-5652-8bfe6dd9-a19e-4ba8-af93-31c4715d2f0c",
            "202401-3121-1051-e4ba1269-c29b-41cb-9a57-cd5154178487",
            "202405-1613-4039-7112783d-0d91-4bbe-add1-f5dbe29f2bc9",
            "202405-2808-0000-c752357d-c752-357d-c752-357d927b2e19",
            "202401-3121-1051-def8f8f0-e1bb-4e76-bfbc-72387389d44e",
            "202405-2808-0000-c839612e-c839-612e-c839-612e3cf00791",
            "202401-3121-1051-fd093956-8e78-4d68-bc44-de36982a4440",
            "202402-1318-5658-325282e2-0029-4766-ab62-6c5f1516001b",
            "202401-3121-1052-e350505b-a99e-4572-9ad9-18d2ba30b4c2",
            "202404-0814-3530-9c5f8024-72ea-4acd-a52c-ffb50d2d9798",
            "202401-3121-1053-f779a500-4b76-49c1-9c5a-6c541b32292c",
            "202402-2014-3625-360a0a57-1268-4f66-b1ff-c7904aff0bf9",
            "202401-3121-1053-c5bce3d9-c611-4918-9f53-44db68b49b9f",
            "202401-3121-1053-1e7826b1-0b45-4387-a62d-2c5f618e9492",
            "202402-1318-5717-56a978ae-fc88-4daa-bf7b-b9e93d713470",
            "202401-3121-1054-ea4782b9-40cb-483a-8308-e12f09006167",
            "202401-3121-1054-e78d2c95-9fc4-4dd0-89b5-aed11b216fab",
            "202402-2817-0614-ae0e81dc-d618-41f3-bc22-baac6c104e7f",
            "202401-3121-1054-aeca42b1-b80a-461f-be77-24d217f116ce",
            "202401-3121-1054-3479ccbf-4bec-4ed9-be1d-4e4923f3afe2",
            "202402-1318-5814-e030373b-e8ea-4fd6-a294-e7084c3558b9",
            "202401-3121-1055-a4080f01-0934-4d14-892b-493308a1dea3",
            "202401-3121-1055-eb484237-abd9-4af2-b2fe-2084560bb530",
            "202401-3121-1055-174ce139-17c3-4468-bbbb-5a00ea8a452c",
            "202408-2109-4400-753615f5-7536-15f5-7536-15f5e5a77df8",
            "202406-1816-0545-bc0e0d6e-ea54-41e7-a245-053c73519393",
            "202409-0608-0000-e2df102a-e2df-102a-e2df-102a497b027e",
            "202401-3121-1056-3e4b670c-8aab-49b9-853d-345e19a09167",
            "202402-1318-5824-a32a978a-7938-433c-b64c-28d5dbb4b240",
            "202401-3121-1056-4dd0a919-ce71-462d-8f1b-9f8a562da83d",
            "202401-3121-1056-51f4f9e7-c963-45eb-9fba-520ebe8fb1a6",
            "202401-3121-1057-77d3ecec-28aa-40d2-843d-85bf982fa196",
            "202409-2415-5213-80cbc05d-6d7b-44fc-9eb2-02ad415c7d8f",
            "202401-3121-1057-8229bfb7-584e-46d7-9ce7-4be0804189ff",
            "202409-0423-0138-91e1e646-c2e5-4089-b69f-c335dd67b811",
            "202409-1714-1340-871b3b80-93ec-4c9a-8c34-ee61bf18f6ab",
            "202401-3121-1057-a0ed70d7-2489-4e98-9f60-6151332ca4e5",
            "202402-1318-5830-bf2e28bc-5621-4765-95e3-585e21289722",
            "202401-3121-1058-257c48f0-46bb-482a-9a0a-e9caba38d612",
            "202410-2316-4926-8231b364-fd22-4ec7-b3cd-00b27698ad75",
            "202401-3121-1058-e18f8fac-dde2-489e-916a-5d7f5649f6fa",
            "202410-1517-5758-85355e32-bda9-48f9-b60f-b5e07f7c4b98",
            "202401-3121-1058-5d6b839d-bfdb-42ea-a31b-e0cf17f740f7",
            "202409-0400-3835-e27483a2-ecae-49fd-8fb1-2e7b1d600f48",
            "202410-3103-4500-65f5f935-65f5-f935-65f5-f935de20c9bb",
            "202410-3109-3400-9c2ac208-9c2a-c208-9c2a-c20859eab4ae",
            "202401-3121-1059-72cff3ac-bc1d-4935-8353-c9a6cfde0840",
            "202408-1416-0557-49aab96f-892d-405d-b5ed-2c8e8cee1d90",
            "202401-3121-1059-157a4194-66b0-487e-916a-f51b5cfb6ade",
            "202402-1318-5838-86f8cd27-c312-430c-a706-f5f48c3b9a2e",
            "202401-3121-1100-b1443fd7-6ec2-4a6a-8b38-6a5a3b6e532c",
            "202411-0614-3208-1f32f599-3994-4753-a326-39d85f94528e",
            "202401-3121-1100-108fb96c-98e0-480e-9e1c-38510e02c3ef",
            "202401-3121-1100-41fb1b13-cea7-40f6-aac7-8d258615f6c1",
            "202402-1318-5846-27aa986e-1f85-4208-ab95-5bd8d0361846",
            "202401-3121-1101-1e2bf723-b2f2-4afc-8fa1-6133adc9e414",
            "202401-3121-1101-c54ea1d9-89b5-4e52-922f-d374285bafb7",
            "202401-3121-1218-7e8044f6-6d45-489a-8b7f-36b101d68b2e",
            "202401-3121-1219-93b36e45-23b1-4301-979f-3cf0486a41db",
            "202412-0210-0000-11dbb60e-11db-b60e-11db-b60ef74b5cb6",
            "202401-3121-1219-6352ffa1-1ea5-44a7-9f26-f44ca59e3d85",
            "202410-3113-5342-6baa990e-2987-49e6-bda7-89f4ad94f73e",
            "202401-3121-1220-1a7c24da-fa77-49a3-8c55-5c0c439bf25c",
            "202412-0316-3417-f234dd84-d982-462b-8721-5adeb387295f",
            "202412-0414-3646-d2056a24-d9ac-45fd-8b94-f955b8ebebfc",
            "202501-0314-2851-0989031b-43c7-4874-a456-9776f7498473",
            "202412-0414-3936-1c110f64-651f-4623-8bff-ec72ee4f60fa",
            "202501-3005-4500-42f1dfc6-42f1-dfc6-42f1-dfc6b4428370",
            "202501-0314-2809-6e15c3c5-6bc7-4cc5-af9a-470a72f38c81",
            "202412-0414-5204-0936b876-18fe-47f4-9eec-715c0535cf37",
            "202409-2415-4106-1bc13160-1e66-42bd-b6e4-dc26f10dea1d",
            "202412-0414-5344-5f4c2159-62a4-4dfa-9494-8067f61a5c9b",
            "202412-1917-2623-baf1d72b-022d-4882-9f8d-80deaf6e392a",
            "202412-0414-5624-3ec7f5b3-caad-4515-b8a4-6cf292b6ef73",
            "202411-2716-3323-98df529d-b5cb-4289-b610-578b3d58dca1",
            "202412-0414-5805-270c479b-dac5-4115-9926-4dc721525430",
            "202412-0414-5931-b7f77553-e4cf-4269-b82a-bf711538c51a",
            "202501-0618-1409-26f8f85c-fed6-4311-be43-ac2e6b842c73",
            "202412-0415-0112-fc2d683a-1121-4a94-8572-3182a511c995",
            "202503-0708-0000-a27d1b0f-a27d-1b0f-a27d-1b0f5b305800",
            "202412-0415-0423-663c4f00-4da3-4935-aae5-b010e834760b",
            "202412-0415-1931-d80f4e33-450e-4d9b-b93b-078385d29a9e",
            "202411-1117-2245-922149b9-f3e5-4569-895c-65e781edc8d9",
            "202412-0415-2214-c3012c65-d91b-482d-909d-70828d8fe93f",
            "202501-2419-5753-ae09c2a6-f1f7-4f75-875b-c5a01fc9a0b2",
            "202412-0415-2840-07e22263-c8e3-475d-aaba-e37505d8078d",
            "202412-0314-4821-3ff07d81-0866-4a0d-94ab-75570dbcf73a",
            "202412-0415-3045-4eb4317b-10a4-4440-9e42-e7c35dd1607d",
            "202412-0415-3334-a2b145f3-2b7b-4933-9b19-c41a65a42c76",
            "202412-0415-3534-8d44f338-48b4-481b-b359-04c30962bf6b",
            "202412-0415-3656-ff7e1aae-1ace-43e0-92d4-d19b63375537",
            "202502-1115-2415-933e933b-ae13-470a-b9d9-c2e2a0f7653c",
            "202412-0415-3901-ff089ad8-2e1e-4e8c-a1e0-88aaabb68382",
            "202412-0415-4058-6d4f1c79-67e9-41a7-828d-94094e4497aa",
            "202505-0919-4006-a0ab510c-b1a9-46c6-9b67-a96fc7cd6d34",
            "202412-0415-4215-02e0fd91-e88e-495f-a1b9-275ec7e3385f",
            "202501-1516-5526-8ddb2d31-3b61-45ff-8ece-5eafe0f8ed7f",
            "202503-0418-0743-d1bed24c-8eca-48a3-a9ac-443bb82948c9",
            "202412-0415-4559-ee7a51b8-1110-4a0c-aa3a-736dea696066",
            "202502-1115-2422-ce814404-cab6-4086-8aa2-38ac1f08c714",
            "202412-0415-4710-58c71e14-ecf6-4e1d-a828-8823ed5ae2ae",
            "202412-0415-4943-daafabd8-6e9c-4122-b75d-679cd7b2469c",
            "202501-1312-3504-defb0da2-e544-4965-af15-53cbe8f5818b",
            "202412-0415-5107-4b1495bc-dc36-40e0-b4e8-351d70cc96aa",
            "202412-0415-5426-6b4d7ada-7fd2-4be6-b122-fbc3c6c80960",
            "202412-0415-5611-8c1eff47-562c-4c4e-ab6c-c639a361c15b",
            "202503-1920-0402-882df8ba-c979-4c95-8098-9521b22eefb2",
            "202506-0517-2628-d496a748-7449-4ad7-950d-0d94d45e4733",
            "202412-0415-5808-4ee6e337-d39c-47cd-855f-e11d0804f7f3",
            "202504-0215-1048-6d3e4483-5253-4d46-a990-a2b2dc464d3b",
            "202412-0415-5947-a02b6f6e-48cb-4fbb-b384-3edfa6ff397c",
            "202412-0416-0054-a513e7ba-2b65-4200-98f1-ac5e016a16be",
            "202412-0416-0202-ca2cf891-27a6-461d-a931-4ae8da9f993a",
            "202412-0416-0305-d4546a8a-664f-407f-99d0-62fe48e31203",
            "202504-2117-4604-c79e8605-4c76-436b-9c63-e3f3e9bf1436",
            "202412-0416-0411-5dae664d-3674-475c-bc45-dcbed1835191",
            "202508-0517-0809-b6476673-bfb6-458b-a138-788a8f3caa4b",
            "202412-0416-0601-b46d762c-4b60-487a-a079-ecd6e7e4f7b9",
            "202505-2918-1411-82905f05-4b25-4449-87f6-4e5ea6e06efe",
            "202412-0416-0804-93a2c647-e183-4c1c-9fbf-b100c8d17ca5",
            "202506-0519-4130-c4791bb9-f693-4339-8eef-68bf4810c98a",
            "202412-0416-0918-c6feaec2-f205-4280-8d89-b190f302ad68",
            "202504-2915-0013-5dd829d5-5d8f-4f28-b4e0-87b78bb1d7a7",
            "202412-0416-1030-14294c96-91f4-4e28-8bde-e874e958353c",
            "202412-0416-1133-a72f6fb3-0591-4c1f-b60f-7333ff7152d7",
            "202507-0215-4623-96de3cea-0539-4eaf-8c81-2884f30cea8a",
            "202507-2315-3806-e9d0f0c2-a279-4300-82b2-6668475d08e7",
            "202412-0416-1242-1775e946-e110-462a-a692-9e1f89a56616",
            "202412-0416-4925-70163cb0-b831-4a26-beb7-1256e72260dd",
            "202507-2214-4258-14bae3d3-8607-4ad2-b0b7-059f3a5aa402",
            "202412-0416-5206-64a80338-5999-4590-8eb5-3babeb814e6d",
            "202507-1114-2408-468d2292-94fe-4b0a-ba4e-07ea48f145ea",
            "202412-0416-5348-4a29de7c-d63f-4d10-b40a-63e5829f85f0",
            "202412-0416-5608-0a3ef9c1-7e20-48a2-9c73-fccb8ded8ccc",
            "202412-0416-5727-9b82970f-3d47-4371-984b-2ef05655a14e",
            "202507-2214-4322-c0f87c98-6c77-4f11-96e0-d45474ec4de0",
            "202412-0416-5845-232aabe0-da3c-4699-b4b9-819ba6ed57e1",
            "202507-2214-4600-ee175338-44db-4687-8301-f93199e895a9",
            "202412-0417-0001-a8ba7d0b-56b7-4a95-8efc-c8b2c7850068",
            "202509-0913-4654-eea0ab45-81fb-4669-bc50-1c4e09189e80",
            "202412-0417-0203-1e41b4f7-8fa4-4d1d-8032-da9cce3e91ee",
            "202412-0417-0414-c8ff95b1-2730-4dd8-a7f5-174c6bbf0d80",
            "202412-0417-0535-8a02de6b-5d0b-4d63-a764-cb7a55153339",
            "202509-2314-0250-a521a9d3-1e7c-4fb9-972d-07e61f17b10d",
            "202512-1018-1914-6f3d33ff-46e9-4efd-9666-48959fb72f1d",
            "202511-1914-4555-c9c081f3-6f9d-452d-bb39-4dc34fe21294",
            "202512-1018-2104-277ecb68-1156-4f32-bbc4-f2c985dd1d38",
            "202512-1119-4425-b8cf467f-b677-4973-a4f3-27c6b64d1cb2",
            "202511-1914-4659-59f2d9d0-f826-4dec-a117-e0cf91b7218f",
            "202512-1018-2314-b8319fc7-0be8-4acf-b50c-c37f59dcf45f",
            "202508-1914-1344-a1a99c68-5605-4873-9345-d58fd2c06415",
            "202511-1914-4807-cb87964f-a275-4e21-85dc-6e4cb3d5c3c2",
            "202512-1018-2417-9d5f53ee-a5d4-48a4-a51b-db004d360cf1",
            "202512-1220-0550-ac90127e-dfed-4785-8a81-0c2a63569ed9",
            "202511-1914-4910-e4c1e9c9-6227-4790-9bca-89083eab9090",
            "202601-0513-1840-c4f3ea9f-8eff-41b6-91d1-4ac77fae0098",
            "202511-1914-5344-ff7def32-6664-4a0a-8ee6-999e70d9ad8d",
            "202510-3114-4223-35a65c20-cf8b-454e-ab39-eaa426b54e0c",
            "202601-0513-1958-e4f73c45-8500-4fd5-96c0-e777ed48de0f",
            "202511-1914-5453-712c3e1b-44a5-4a78-a556-655a462e7fb4",
            "202512-1918-3018-925819e2-7bfc-4e60-a624-05d1e2f2d4a3",
            "202601-0514-2413-93bce02f-ae00-47a3-a50d-54fb0f1a90bd",
            "202512-1917-1311-3b717a95-d109-4453-95b1-387f1d891d85",
            "202601-0513-3537-15cded76-725e-42a1-8dfa-75137ca2e3bf",
            "202507-2214-4532-1db70cd6-e70c-4982-aeba-b8c6080d583f",
            "202601-0514-2514-e9a2b409-b709-405e-9e1b-1bb2db0c2a64",
            "202601-0513-3636-ee2a8cac-f766-440e-9b44-51cbd464b0c4",
            "202601-0514-2611-280f0249-d258-47d4-bda6-86e6c8361ebc",
            "202510-3014-5736-fef41f44-75b1-45f6-b080-af74fa3247c8",
            "202510-3114-4311-018ff58d-d864-4362-9440-31b18d5ec633",
            "202601-0515-5857-d26cc3dc-f31d-471c-b385-d6efb7634150",
            "202510-3114-4024-97788a06-92f1-46e1-b99e-2a788e13fd32",
            "202601-0915-4436-1a0b5099-0801-44d2-aeaf-2cae85c3c2cd",
            "202601-0516-0046-93a9850e-fcf5-42fa-9186-e810582b6ae2",
            "202601-0915-4742-67a674c6-6ed6-406f-82a8-a336df5e760b",
            "202601-0516-0215-2613e8ec-6067-4970-b52c-ae3d3f441ddb",
            "202602-1915-1227-206ae158-5ed8-4639-a4bb-dd08be1e7800",
            "202602-1316-0945-2f9e08d7-cb63-4e19-a6f1-49fd215c25e6",
            "202601-0516-0312-51e47e5e-382c-4f60-a2c4-38e289691fe8",
            "202602-2319-0543-ec5188d1-ab2f-4cac-bcbf-35b8c799550c",
            "202602-1915-1602-912f9063-c1d8-4a8f-b8c6-cf7cfea82015",
            "202601-0516-3419-298e30d3-f071-4d50-95c3-fda94ac7e259",
            "202510-3114-4132-fbfdab32-a0d0-424a-ba61-201053ad4840",
            "202602-1915-2354-20951452-6d28-4ff9-9a1f-394149fd1065",
            "202601-0516-3620-cdb3a892-4a8c-4965-9a0f-3cedbb821121",
            "202602-1916-3948-4645fc7f-ae32-4fe5-899b-73fa784b4236",
            "202601-0516-3821-6546fc87-586d-4564-8bc8-a97cee9383b0",
            "202603-1018-5742-00b10fac-6956-4f5b-be57-84380f384433",
            "202602-1916-4203-109117f0-f76a-4237-8788-0df31015e316",
            "202601-0519-5703-b98aa6a3-0a30-49d9-8ba9-e381dbed6b5b",
            "202602-1916-4325-58ca58f7-4576-4527-9ca9-0f69cc1d7a2e",
            "202603-2315-4153-a4bea90c-3e7d-4d4c-9adb-28aba2338407",
            "202510-2118-4223-18093ff4-873b-4f4d-bdc9-1b92744737c0",
            "202601-0519-5807-e02643cc-e0d8-439c-adcc-ab6b8181a8c2",
            "202601-3016-5055-d330cef9-b02f-4426-b980-858aa6f450ed",
            "202602-1916-4836-badc8503-ae7e-430a-9d62-161b51151ef7",
            "202601-0519-5918-70573891-52fd-4cca-9471-22d28b0358ff",
            "202604-0718-3251-d9ae71ef-000c-40f0-afd0-9c4a81d132b4",
            "202601-0520-0032-001b1bfe-a4fd-437e-acdf-2a67b3b93878",
            "202604-2815-3413-b7f178a3-d8df-4042-ab5d-fced24fc44b0",
            "202604-1417-1626-2d58a2bc-2a71-4beb-a10a-f911bb7373eb",
            "202603-1715-0238-f7c7e679-6011-4d06-92b6-6499a5e97e02",
            "202604-2813-5306-d52a60f4-8a2a-41ed-9f96-843c4d660256",
            "202604-2114-5808-0da3494f-c4a3-4460-b421-96d8f0ec77db",
            "202604-1417-2023-781d52db-49b7-4a41-a7ff-933abc82f27f",
            "202604-2114-5523-3d1ba13b-5db3-4cb6-905b-902bf5260329",
            "202603-0316-1422-568bff17-a01d-41e7-80eb-1dc817b55d8c"
    );



    @Override
    public StarcardAgentDataGoldinDO getStarcardAgentDataGoldin(Long id) {
        return starcardAgentDataGoldinMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentDataGoldinDO> getStarcardAgentDataGoldinPage(AppStarcardAgentDataGoldinPageReqVO pageReqVO) {
        return starcardAgentDataGoldinMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<AppStarcardAgentDataGoldinRespVO> getStarcardAgentDataGoldinPageVO(AppStarcardAgentDataGoldinPageReqVO pageReqVO) {
        PageResult<StarcardAgentDataGoldinDO> pageResult = getStarcardAgentDataGoldinPage(pageReqVO);
        PageResult<AppStarcardAgentDataGoldinRespVO> voPageResult = BeanUtils.toBean(pageResult, AppStarcardAgentDataGoldinRespVO.class);
        voPageResult.getList().forEach(vo -> {
            if (vo.getBuyerPremium() != null && vo.getCurrentPrice() != null) {
                BigDecimal multiplier = BigDecimal.valueOf(100 + vo.getBuyerPremium()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                vo.setTotalPrice(vo.getCurrentPrice().multiply(multiplier).setScale(2, RoundingMode.HALF_UP));
                vo.setResponseData(null);
            }
        });
        return voPageResult;
    }

    @Override
    public String syncDataFromGoldin() {
        HttpHeaders headers = buildHeaders();
        int totalPages = Integer.MAX_VALUE;

        for (int page = 0; page < totalPages; page++) {
            int from = page * PAGE_SIZE;
            GoldinApiResponseVO vo = fetchPage(from, headers);
            if (vo == null) {
                break;
            }
            List<GoldinApiResponseVO.LotDTO> lots = vo.getSearchalgolia().getLots();
            if (CollUtil.isEmpty(lots)) {
                break;
            }
            // 第一页拿到 total 后计算总页数
            if (page == 0) {
                Integer total = vo.getSearchalgolia().getTotal();
                if (total != null && total > 0) {
                    totalPages = (int) Math.ceil((double) total / PAGE_SIZE);
                    log.info("Total lots: {}, total pages: {}", total, totalPages);
                }
            }
            batchUpsert(lots);
        }

        return "Goldin sync completed";
    }

    /**
     * 构建请求头（复刻 Python 脚本）
     */
    private HttpHeaders buildHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Accept", "application/json, text/plain, */*");
        headers.set("Accept-Language", "zh-CN,zh;q=0.9,en;q=0.8");
        headers.set("Origin", "https://goldin.co");
        headers.set("Referer", "https://goldin.co/");
        headers.set("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/148.0.0.0 Safari/537.36");
        headers.set("Authorization", "undefined");
        headers.set("sec-ch-ua", "\"Chromium\";v=\"148\", \"Google Chrome\";v=\"148\", \"Not/A)Brand\";v=\"99\"");
        headers.set("sec-ch-ua-mobile", "?0");
        headers.set("sec-ch-ua-platform", "\"macOS\"");
        return headers;
    }

    /**
     * 抓取一页数据
     *
     * @return GoldinApiResponseVO，null 表示接口异常（终止同步）
     */
    private GoldinApiResponseVO fetchPage(int from, HttpHeaders headers) {
        Map<String, Object> search = new HashMap<>();
        search.put("queryType", "Highest_Bids");
        search.put("size", PAGE_SIZE);
        search.put("from", from);
        search.put("show_only", "Sold");
        search.put("auction_id", AUCTION_IDS);
        search.put("hasAnalyticsConsent", true);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("search", search);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);
        log.info("Fetching Goldin data: from={}, size={}", from, PAGE_SIZE);

        try {
            ResponseEntity<GoldinApiResponseVO> response = restTemplate.exchange(
                    GOLDIN_API_URL, HttpMethod.POST, requestEntity, GoldinApiResponseVO.class);

            GoldinApiResponseVO body = response.getBody();
            if (body == null || body.getSearchalgolia() == null) {
                log.warn("Empty response body at from={}", from);
                return null;
            }

            if (CollUtil.isEmpty(body.getSearchalgolia().getLots())) {
                log.info("No more lots at from={}, sync complete", from);
                return null;
            }

            return body;
        } catch (Exception e) {
            log.error("Error fetching Goldin data at from={}", from, e);
            return null;
        }
    }

    /**
     * 批量新增或更新拍品数据
     */
    private void batchUpsert(List<GoldinApiResponseVO.LotDTO> lots) {
        List<String> lotIds = convertList(lots, GoldinApiResponseVO.LotDTO::getLotId);
        List<StarcardAgentDataGoldinDO> existingList = starcardAgentDataGoldinMapper.selectList(
                new LambdaQueryWrapperX<StarcardAgentDataGoldinDO>()
                        .in(StarcardAgentDataGoldinDO::getLotId, lotIds)
        );
        Map<String, StarcardAgentDataGoldinDO> existingMap = convertMap(existingList,
                StarcardAgentDataGoldinDO::getLotId);

        List<StarcardAgentDataGoldinDO> toInsert = new ArrayList<>();
        List<StarcardAgentDataGoldinDO> toUpdate = new ArrayList<>();

        for (GoldinApiResponseVO.LotDTO lot : lots) {
            StarcardAgentDataGoldinDO existDo = existingMap.get(lot.getLotId());
            if (existDo != null) {
                copyLotToDO(existDo, lot);
                toUpdate.add(existDo);
            } else {
                StarcardAgentDataGoldinDO newDo = new StarcardAgentDataGoldinDO();
                copyLotToDO(newDo, lot);
                toInsert.add(newDo);
                //解析后入卡牌库
                cardParseHelper.processItem(
                        lot,
                        GoldinApiResponseVO.LotDTO::getTitle,
                        l -> buildGoldinImageUrl(l.getPrimaryImageName(), l.getLotId()),
                        "goldin",
                        (item, cardBase) -> {
                            String status = item.getStatus();
                            if ("Completed_Sold".equals(status)) {
                                saveGoldinSold(item, cardBase.getId(), cardBase.getGrade(), cardBase.getGrader());
                            } else if ("Active".equals(status)) {
                                saveGoldinListing(item, cardBase.getId());
                            }
                        }
                );
            }
        }

        if (CollUtil.isNotEmpty(toInsert)) {
            starcardAgentDataGoldinMapper.insertBatch(toInsert);
        }
        if (CollUtil.isNotEmpty(toUpdate)) {
            starcardAgentDataGoldinMapper.updateBatch(toUpdate);
        }

        int insertCount = toInsert.size();
        int updateCount = toUpdate.size();
        if (insertCount > 0 || updateCount > 0) {
            log.info("Page processed: insert={}, update={}", insertCount, updateCount);
        }
    }

    /**
     * 将 API 返回的 Lot 数据拷贝到 DO
     */
    private void copyLotToDO(StarcardAgentDataGoldinDO doObj, GoldinApiResponseVO.LotDTO lot) {
        doObj.setLotId(lot.getLotId());
        doObj.setTitle(lot.getTitle());
        doObj.setCurrentPrice(lot.getCurrentPrice());
        doObj.setBuyerPremium(lot.getBuyerPremium());
        doObj.setAuctionId(lot.getAuctionId());
        doObj.setAuctionType(lot.getAuctionType());
        doObj.setCompanyId(lot.getCompanyId());
        doObj.setLotNumber(lot.getLotNumber());
        doObj.setMetaSlug(lot.getMetaSlug());
        doObj.setMinBidPrice(lot.getMinBidPrice());
        doObj.setNumberOfBids(lot.getNumberOfBids());
        doObj.setPrimaryImageName(lot.getPrimaryImageName());
        doObj.setReserveAmount(lot.getReserveAmount());
        doObj.setStatus(lot.getStatus());
        doObj.setEndTimestamp(parseDateTime(lot.getEndTimestamp()));
        doObj.setStartTimestamp(parseDateTime(lot.getStartTimestamp()));
        doObj.setResponseData(JSONUtil.toJsonStr(lot));
    }

    private LocalDateTime parseDateTime(String dateStr) {
        if (StrUtil.isBlank(dateStr)) {
            return null;
        }
        DateTime dateTime = DateUtil.parse(dateStr);
        if (dateTime == null) {
            return null;
        }
        return dateTime.toLocalDateTime();
    }

    /**
     * 保存 Goldin 已售价格
     */
    private void saveGoldinSold(GoldinApiResponseVO.LotDTO lot, Long cardBaseId, String grade, String grader) {
        StarcardAgentCardPriceSoldDO priceSoldDO = new StarcardAgentCardPriceSoldDO()
                .setCardBaseId(cardBaseId)
                .setSource("goldin_"+lot.getLotId())
                .setSourceType(AgentCardSourceTypeEnum.CRAWL.getCode())
                .setSoldPrice(calculatePriceWithBuyerPremium(lot.getCurrentPrice(), lot.getBuyerPremium()))
                .setCurrencyOriginal("USD")
                .setSoldDate(parseDateTime(lot.getEndTimestamp()))
                .setGrade(grade)
                .setGrader(grader);
        starcardAgentCardPriceSoldMapper.insert(priceSoldDO);
    }

    /**
     * 保存 Goldin 在售价格
     */
    private void saveGoldinListing(GoldinApiResponseVO.LotDTO lot, Long cardBaseId) {
        Integer buyerPremium = lot.getBuyerPremium();
        StarcardAgentCardPriceListingDO priceListingDO = new StarcardAgentCardPriceListingDO()
                .setCardBaseId(cardBaseId)
                .setSource("goldin_"+lot.getLotId())
                .setSourceType(AgentCardSourceTypeEnum.CRAWL.getCode())
                .setPriceOriginal(calculatePriceWithBuyerPremium(lot.getMinBidPrice(), buyerPremium))
                .setCurrentBid(calculatePriceWithBuyerPremium(lot.getCurrentPrice(), buyerPremium))
                .setBidCount(lot.getNumberOfBids())
                .setCurrencyOriginal("USD")
                .setListingUrl(buildGoldinUrl(lot));
        starcardAgentCardPriceListingService.insert(priceListingDO);
    }


    /**
     * 构建 Goldin 商品链接
     */
    private String buildGoldinUrl(GoldinApiResponseVO.LotDTO lot) {
        if (StrUtil.isNotBlank(lot.getMetaSlug()) && StrUtil.isNotBlank(lot.getAuctionId())) {
            return "https://goldin.co/auctions/" + lot.getAuctionId() + "/" + lot.getMetaSlug();
        }
        return null;
    }

    /**
     * 计算含买家佣金的实际价格：price * (100 + buyerPremium) / 100
     */
    private BigDecimal calculatePriceWithBuyerPremium(BigDecimal price, Integer buyerPremium) {
        if (price == null || buyerPremium == null) {
            return price;
        }
        BigDecimal multiplier = BigDecimal.valueOf(100 + buyerPremium)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return price.multiply(multiplier).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 构建 Goldin 图片 URL：如果以 http 开头则直接使用，否则拼接 CDN 地址
     */
    private static String buildGoldinImageUrl(String primaryImageName, Object lotId) {
        if (StrUtil.isBlank(primaryImageName)) {
            return null;
        }
        if (StrUtil.startWith(primaryImageName, "http", true)) {
            return primaryImageName;
        }
        return "https://d2tt46f3mh26nl.cloudfront.net/public/Lots/"
                + lotId + "/" + primaryImageName + "@2x";
    }

    @Override
    public void reprocessGoldinData() {
        starcardAgentDataGoldinMapper.scanAllWithTitle(ctx -> {
            StarcardAgentDataGoldinDO item = ctx.getResultObject();
            log.warn("==========Reprocessing Goldin data===========: {}", item.getId());
            cardParseHelper.processItem(
                    item,
                    StarcardAgentDataGoldinDO::getTitle,
                    l -> buildGoldinImageUrl(l.getPrimaryImageName(), l.getLotId()),
                    "goldin", (doItem, cardBase) -> {}
            );
            item.setCreator("1");
            starcardAgentDataGoldinMapper.updateById(item);
            log.warn("==========Reprocessing Goldin data 执行完毕===========: {}", item.getId());
        });
    }

    private void validateStarcardAgentDataGoldinExists(Long id) {
        if (starcardAgentDataGoldinMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_DATA_GOLDIN_NOT_EXISTS);
        }
    }

}
