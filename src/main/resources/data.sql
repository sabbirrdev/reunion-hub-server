-- =========================
-- DEFAULT PASSWORD POLICY
-- =========================

INSERT INTO password_policy (
    active,
    entry_app_user_code,
    entry_date,
    entry_user,
    update_app_user_code,
    alphanumeric,
    match_username,
    min_length,
    name,
    password_age,
    password_remember,
    sequential,
    special_char,
    upper_lower
)
SELECT
    true,
    NULL,
    NOW(),
    0,
    NULL,
    false,
    false,
    5,
    'Simple Policy',
    60,
    NULL,
    false,
    false,
    false
    WHERE NOT EXISTS (
    SELECT 1
    FROM password_policy
    WHERE name = 'Simple Policy'
);




-- =========================
-- DEFAULT SUPPORT USER
-- =========================

INSERT INTO app_user (
    username,
    display_name,
    password,
    password_policy_id,
    user_type_id,
    app_user_type,
    is_account_expired,
    is_credentials_expired,
    is_account_locked,
    otp,
    entry_user,
    entry_date
)
SELECT
    'support',
    'Support User',
    '$2a$12$O1O1SDwLnFpG7jkF5khVvudU79ThSLYoLF/ykQXKgyIYULWzlZTZu',
    1,
    2,
    'SUPPORT',
    FALSE,
    FALSE,
    FALSE,
    NULL,
    1,
    NOW()
    WHERE NOT EXISTS (
    SELECT 1
    FROM app_user
    WHERE username = 'support'
);

INSERT INTO platform_configuration(
    percentage_charge,
    active,
    entry_user,
    entry_date
)
SELECT
    5.00,
    true,
    0,
    NOW()
    WHERE NOT EXISTS (
    SELECT 1
    FROM platform_configuration
    WHERE active = true
    );

