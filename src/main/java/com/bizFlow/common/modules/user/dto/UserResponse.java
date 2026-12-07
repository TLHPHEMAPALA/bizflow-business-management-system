package com.bizFlow.common.modules.user.dto;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        String role,
        boolean active,
        LocalDateTime createdAt
) {
}

//record කියන්නේ මොකක්ද?
//Java 21 වල record භාවිත කරලා immutable data carrier එකක් හදන්න පුළුවන්.
//
//සාමාන්‍ය DTO class එකක getters, constructor වගේ දේවල් ලියන්න ඕනේ. Record එකෙන් ඒ boilerplate code අඩු වෙනවා.
