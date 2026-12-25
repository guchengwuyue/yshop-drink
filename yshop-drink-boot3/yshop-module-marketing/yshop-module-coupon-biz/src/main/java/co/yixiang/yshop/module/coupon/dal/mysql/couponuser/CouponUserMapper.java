package co.yixiang.yshop.module.coupon.dal.mysql.couponuser;

import java.util.*;

import co.yixiang.yshop.framework.common.pojo.PageResult;
import co.yixiang.yshop.framework.mybatis.core.query.LambdaQueryWrapperX;
import co.yixiang.yshop.framework.mybatis.core.mapper.BaseMapperX;
import co.yixiang.yshop.module.coupon.dal.dataobject.couponuser.CouponUserDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import co.yixiang.yshop.module.coupon.controller.admin.couponuser.vo.*;

/**
 * 用户领的优惠券 Mapper
 *
 * @author yshop
 */
@Mapper
public interface CouponUserMapper extends BaseMapperX<CouponUserDO> {

    /**
     * 乐观核销：仅当优惠券仍为未使用时更新为已使用
     */
    @Update("UPDATE yshop_coupon_user SET status = #{usedStatus} " +
            "WHERE id = #{id} AND user_id = #{userId} AND status = #{unusedStatus}")
    int useCoupon(@Param("id") Integer id,
                  @Param("userId") Integer userId,
                  @Param("unusedStatus") Integer unusedStatus,
                  @Param("usedStatus") Integer usedStatus);

    /**
     * 乐观回退：仅当优惠券为已使用时回退为未使用
     */
    @Update("UPDATE yshop_coupon_user SET status = #{unusedStatus} " +
            "WHERE id = #{id} AND status = #{usedStatus}")
    int releaseCoupon(@Param("id") Integer id,
                      @Param("unusedStatus") Integer unusedStatus,
                      @Param("usedStatus") Integer usedStatus);

    default PageResult<CouponUserDO> selectPage(CouponUserPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CouponUserDO>()
                .eqIfPresent(CouponUserDO::getShopId, reqVO.getShopId())
                .likeIfPresent(CouponUserDO::getShopName, reqVO.getShopName())
                .eqIfPresent(CouponUserDO::getTitle, reqVO.getTitle())
                .eqIfPresent(CouponUserDO::getLeast, reqVO.getLeast())
                .eqIfPresent(CouponUserDO::getValue, reqVO.getValue())
                .eqIfPresent(CouponUserDO::getType, reqVO.getType())
                .eqIfPresent(CouponUserDO::getScore, reqVO.getScore())
                .eqIfPresent(CouponUserDO::getInstructions, reqVO.getInstructions())
                .eqIfPresent(CouponUserDO::getImage, reqVO.getImage())
                .eqIfPresent(CouponUserDO::getUserId, reqVO.getUserId())
                .eqIfPresent(CouponUserDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CouponUserDO::getCouponId, reqVO.getCouponId())
                .eqIfPresent(CouponUserDO::getExchangeCode, reqVO.getExchangeCode())
                .orderByDesc(CouponUserDO::getId));
    }

    default List<CouponUserDO> selectList(CouponUserExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CouponUserDO>()
                .eqIfPresent(CouponUserDO::getShopId, reqVO.getShopId())
                .likeIfPresent(CouponUserDO::getShopName, reqVO.getShopName())
                .eqIfPresent(CouponUserDO::getTitle, reqVO.getTitle())
                .eqIfPresent(CouponUserDO::getLeast, reqVO.getLeast())
                .eqIfPresent(CouponUserDO::getValue, reqVO.getValue())
                .eqIfPresent(CouponUserDO::getType, reqVO.getType())
                .eqIfPresent(CouponUserDO::getScore, reqVO.getScore())
                .eqIfPresent(CouponUserDO::getInstructions, reqVO.getInstructions())
                .eqIfPresent(CouponUserDO::getImage, reqVO.getImage())
                .eqIfPresent(CouponUserDO::getUserId, reqVO.getUserId())
                .eqIfPresent(CouponUserDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CouponUserDO::getCouponId, reqVO.getCouponId())
                .eqIfPresent(CouponUserDO::getExchangeCode, reqVO.getExchangeCode())
                .orderByDesc(CouponUserDO::getId));
    }

}
