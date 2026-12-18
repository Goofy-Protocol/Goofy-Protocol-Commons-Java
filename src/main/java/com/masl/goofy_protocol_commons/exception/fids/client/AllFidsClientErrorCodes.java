package com.masl.goofy_protocol_commons.exception.fids.client;

// 3_XXX_YYY
public class AllFidsClientErrorCodes {
    public static final int INVALID_JSON = 3_001_001;
    public static final int HANDLE_NOT_FOUND = 3_001_002;

    public static final int LOGIN_ENTRY_ALREADY_EXISTS = 3_003_001;
    public static final int LOGIN_ENTRY_NOT_FOUND = 3_003_002;
    public static final int LOGIN_ENTRY_INVALID = 3_003_003;

    public static final int INVALID_SIGNED_OBJECT = 3_004_001;
    public static final int INVALID_PUBLIC_KEY = 3_004_002;
    public static final int INVALID_PUBLIC_KEY_HANDLE_MAPPING = 3_004_003;

    public static final int IDENTITY_ENTRY_ALREADY_EXISTS = 3_005_001;
    public static final int IDENTITY_ENTRY_NOT_FOUND = 3_005_002;
    public static final int IDENTITY_ENTRY_INVALID = 3_005_003;
    public static final int IDENTITY_ENTRY_QUOTA_EXCEEDED = 3_005_004;

    public static final int SERVICE_ENTRY_QUOTA_EXCEEDED = 3_006_001;
    public static final int SERVICE_ENTRY_NOT_FOUND = 3_006_002;
    public static final int SERVICE_ENTRY_INVALID = 3_006_003;

    public static final int SERVICE_BUCKET_PERMS_INVALID = 3_007_001;
    public static final int SERVICE_BUCKET_NOT_FOUND = 3_007_002;
    public static final int SERVICE_BUCKET_QUOTA_EXCEEDED = 3_007_003;

    public static final int SERVICE_TABLE_NOT_FOUND = 3_008_001;
    public static final int SERVICE_TABLE_QUOTA_EXCEEDED = 3_008_002;
    public static final int SERVICE_TABLE_LOCK_INVALID = 3_008_003;
    public static final int SERVICE_TABLE_LOCK_REQUEST_INVALID = 3_008_004;
    public static final int SERVICE_TABLE_INVALID_MIGRATION = 3_008_005;
    public static final int SERVICE_TABLE_ENTRY_INVALID = 3_008_006;
    public static final int SERVICE_TABLE_INSERT_ENTRY_INVALID = 3_008_007;
    public static final int SERVICE_TABLE_QUERY_INVALID = 3_008_008;
}
