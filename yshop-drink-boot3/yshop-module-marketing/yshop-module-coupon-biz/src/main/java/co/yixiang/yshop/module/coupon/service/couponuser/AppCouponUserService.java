package co.yixiang.yshop.module.coupon.service.couponuser;

import co.yixiang.yshop.module.coupon.controller.app.coupon.vo.AppMyCouponVO;
import co.yixiang.yshop.module.coupon.dal.dataobject.couponuser.CouponUserDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 用户领的优惠券 Service 接口
 *
 * @author yshop
 */
public interface AppCouponUserService extends IService<CouponUserDO> {

    /**
     * 获取我的优惠券列表
     * @param shopId 店铺id
     * @param type
     * @param page
     * @param pagesize
     * @return
     */
    List<AppMyCouponVO> getList(Long uid, Long shopId,int type, int page, int pagesize);

    /**
     * 乐观核销优惠券（未使用 → 已使用），失败抛业务异常
     *
     * @param couponUserId 用户优惠券 id
     * @param uid          用户 id
     */
    void useCoupon(Integer couponUserId, Long uid);

    /**
     * 乐观回退优惠券（已使用 → 未使用）
     *
     * @param couponUserId 用户优惠券 id
     */
    void releaseCoupon(Integer couponUserId);

}
