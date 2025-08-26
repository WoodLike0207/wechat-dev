package com.lb.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lb.api.feign.FileMicroServiceFeign;
import com.lb.base.BaseInfoProperties;
import com.lb.enums.Sex;
import com.lb.grace.result.GraceJSONResult;
import com.lb.grace.result.ResponseStatusEnum;
import com.lb.mapper.UsersMapper;
import com.lb.pojo.Users;
import com.lb.pojo.bo.RegistLoginBO;
import com.lb.service.UsersService;
import com.lb.utils.DesensitizationUtil;
import com.lb.utils.LocalDateUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author WoodLike
 * @since 2025-08-25
 */
@Service
public class UsersServiceImpl extends BaseInfoProperties implements UsersService {
    @Resource
    private UsersMapper usersMapper;

    private static final String USER_FACE1 = "";

    @Override
    public Users queryMobileIfExist(String mobile) {
        return usersMapper.selectOne(
                new QueryWrapper<Users>()
                        .eq("mobile",mobile)
        );
    }

    @Transactional
    @Override
    public Users createUsers(String mobile, String nickname) {
        Users user = new Users();

        user.setMobile(mobile);

        String uuid = UUID.randomUUID().toString();
        String[] split = uuid.split("-");
        String wechatNum = "wx" + split[0] + split[1];
        user.setWechatNum(wechatNum);

        String qrCodeUrl = getQrCodeUrl(wechatNum, TEMP_STRING);
        user.setWechatNumImg(qrCodeUrl);

        if (StringUtils.isBlank(nickname)) {
            user.setNickname("用户" + DesensitizationUtil.commonDisplay(mobile));
        }else {
            user.setNickname(nickname);
        }
        user.setRealName("");

        user.setSex(Sex.secret.type);
        user.setFace(USER_FACE1);
        user.setFriendCircleBg(USER_FACE1);
        user.setEmail("");


        user.setBirthday(LocalDateUtils
                        .parseLocalDate("1980-01-01",LocalDateUtils.DATE_PATTERN));

        user.setCountry("中国");
        user.setProvince("");
        user.setCity("");
        user.setDistrict("");

        user.setCreatedTime(LocalDateTime.now());
        user.setUpdatedTime(LocalDateTime.now());

        usersMapper.insert(user);

        return user;
    }

    @Resource
    private FileMicroServiceFeign fileMicroServiceFeign;

    private String getQrCodeUrl(String wechatNumber, String userId) {
        try {
            return fileMicroServiceFeign.generatorQrCode(wechatNumber,userId);
        } catch (Exception e) {
            return null;
        }
    }

}
