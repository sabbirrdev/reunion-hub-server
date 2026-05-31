package com.msrtechnologiesbd.ReUnionHub.config;
import com.msrtechnologiesbd.ReUnionHub.sys.model.CurrentUserInfo;
import com.msrtechnologiesbd.ReUnionHub.sys.utils.ParticipantType;
import org.springframework.stereotype.Component;
/**
 * @Author Md. Sabbir Hossain
 * @Email sabbirr883@gmail.com
 * @Since September 27, 2025
 * @version 0.0.1
 */

@Component
public class CurrentUserContext {
    private static final ThreadLocal<CurrentUserInfo> currentUser = new ThreadLocal<>();

    public static void set(CurrentUserInfo userInfo) {
        currentUser.set(userInfo);
    }

    public static CurrentUserInfo get() {
        return currentUser.get();
    }

    public static void clear() {
        currentUser.remove();
    }

    public static Long getUserId() {
        return currentUser.get() != null ? currentUser.get().getUserId() : null;
    }

    public static ParticipantType getRole() {
        return currentUser.get() != null ? currentUser.get().getRole() : null;
    }

}
