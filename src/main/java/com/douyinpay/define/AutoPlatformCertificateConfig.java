package com.douyinpay.define;

import com.douyinpay.api.DefaultDouyinpayClient;
import com.douyinpay.component.certificate.AutoCertificateProvider;
import com.douyinpay.component.certificate.CertificateProvider;
import com.douyinpay.component.crypto.AutoSm2Verifier;
import com.douyinpay.component.crypto.IVerifier;
import com.douyinpay.component.crypto.RsaVerifier;
import com.douyinpay.component.crypto.Sm2Verifier;
import com.douyinpay.component.http.DefaultHttpClientBuilder;
import com.douyinpay.exception.DouyinpayException;
import com.douyinpay.util.PemUtil;
import okhttp3.OkHttpClient;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;


/**
 * 自动平台证书配置
 * 【注意】：该配置类为自动平台证书配置，应该作为全局唯一变量，不可重复创建。
 */
public final class AutoPlatformCertificateConfig {

    private static final Logger logger = LoggerFactory.getLogger(AutoPlatformCertificateConfig.class);
    private static final int DEFAULT_MAX_CLOCK_OFFSET_SECONDS = 300;

    private int maxClockOffsetSeconds = DEFAULT_MAX_CLOCK_OFFSET_SECONDS;

    private String mchId;//商户id

    /**
     * 签名算法类型，推荐：RSA
     */
    private String signType = "RSA";

    /**
     * 证书序列号
     */
    private String merchantSerialNumber;


    /**
     * 商户私钥；下面二者传任意一个就可以
     */
    private String privateKey;
    /**
     * 商户私钥路径
     */
    private String privateKeyPath;


    /**
     * 敏感信息对称加密算法类型，推荐：AEAD-AES-256-GCM
     */
    private String encryptType = "AEAD-AES-256-GCM";

    /**
     * 敏感信息对称加密算法密钥
     */
    private String encryptKey;

    /**
     * 自定义HTTP Header
     */
    private Map<String, String> customHeaders;

    private CertificateProvider certificateProvider;

    /**
     * 自定义网络客户端
     * null 使用默认客户端。
     */
    private OkHttpClient okHttpClient;

    /**
     * 连接超时，单位：毫秒
     */
    private int connectTimeout = 3000;

    /**
     * 读取超时，单位：毫秒
     */
    private int readTimeout = 15000;

    /**
     * 写超时，单位：毫秒
     */
    private int writeTimeout = 15000;


    public static class AutoSM2ConfigBuilder {

        private String mchId;
        private String merchantSerialNumber;
        private String encryptKey;

        // 二选一
        private String privateKey;
        private String privateKeyPath;

        private OkHttpClient okHttpClient;
        private int connectTimeoutMs = 3000;
        private int readTimeoutMs = 15000;
        private int writeTimeoutMs = 15000;

        /** 必须在 build 前设置，首次下载和后台刷新使用此网络配置。 */
        public AutoSM2ConfigBuilder okHttpClient(OkHttpClient okHttpClient) {
            this.okHttpClient = okHttpClient;
            return this;
        }

        public AutoSM2ConfigBuilder connectTimeoutMs(int connectTimeoutMs) {
            this.connectTimeoutMs = connectTimeoutMs;
            return this;
        }

        public AutoSM2ConfigBuilder readTimeoutMs(int readTimeoutMs) {
            this.readTimeoutMs = readTimeoutMs;
            return this;
        }

        public AutoSM2ConfigBuilder writeTimeoutMs(int writeTimeoutMs) {
            this.writeTimeoutMs = writeTimeoutMs;
            return this;
        }


        public AutoSM2ConfigBuilder mchId(String mchId) {
            this.mchId = mchId;
            return this;
        }

        public AutoSM2ConfigBuilder merchantSerialNumber(String merchantSerialNumber) {
            this.merchantSerialNumber = merchantSerialNumber;
            return this;
        }

        public AutoSM2ConfigBuilder privateKeyPath(String privateKeyPath) {
            this.privateKeyPath = privateKeyPath;
            return this;
        }

        public AutoSM2ConfigBuilder privateKey(String privateKey) {
            this.privateKey = privateKey;
            return this;
        }

        public AutoSM2ConfigBuilder encryptKey(String encryptKey) {
            this.encryptKey = encryptKey;
            return this;
        }

        public AutoPlatformCertificateConfig build() {
            if (StringUtils.isEmpty(mchId)) {
                throw new DouyinpayException("mchId不能为空");
            }
            if (StringUtils.isEmpty(merchantSerialNumber)) {
                throw new DouyinpayException("merchantSerialNumber不能为空");
            }
            if (StringUtils.isEmpty(encryptKey)) {
                throw new DouyinpayException("encryptKey不能为空");
            }
            if (StringUtils.isEmpty(privateKey) && StringUtils.isEmpty(privateKeyPath)) {
                throw new DouyinpayException("缺少私钥配置信息");
            }
            AutoPlatformCertificateConfig config = new AutoPlatformCertificateConfig();
            config.setMchId(mchId);
            config.setSignType(Constants.SIGN_TYPE_SM2);
            config.setMerchantSerialNumber(merchantSerialNumber);
            config.setEncryptType(Constants.ENCRYPT_TYPE_SM4);
            config.setEncryptKey(encryptKey);
            config.setPrivateKey(privateKey);
            config.setPrivateKeyPath(privateKeyPath);
            config.setConnectTimeout(connectTimeoutMs);
            config.setReadTimeout(readTimeoutMs);
            config.setWriteTimeout(writeTimeoutMs);
            config.okHttpClient = new DefaultHttpClientBuilder().okHttpClient(okHttpClient)
                    .connectTimeoutMs(connectTimeoutMs).readTimeoutMs(readTimeoutMs)
                    .writeTimeoutMs(writeTimeoutMs).build();
            config.setCertificateProvider(
                    new AutoCertificateProvider.Builder()
                            .merchantId(mchId)
                            .signType(Constants.SIGN_TYPE_SM2)
                            .encryptKey(encryptKey)
                            .douyinpayClient(new DefaultDouyinpayClient(mchId, Constants.SIGN_TYPE_SM2, Constants.ENCRYPT_TYPE_SM4, config.praticalPrivateKey(), encryptKey, merchantSerialNumber, config.okHttpClient))
                            .build());

            return config;
        }
    }

    public static class AutoRSAConfigBuilder {

        private String mchId;
        private String merchantSerialNumber;
        private String encryptKey;

        // 二选一
        private String privateKey;
        private String privateKeyPath;

        private OkHttpClient okHttpClient;
        private int connectTimeoutMs = 3000;
        private int readTimeoutMs = 15000;
        private int writeTimeoutMs = 15000;

        /** 必须在 build 前设置，首次下载和后台刷新使用此网络配置。 */
        public AutoRSAConfigBuilder okHttpClient(OkHttpClient okHttpClient) {
            this.okHttpClient = okHttpClient;
            return this;
        }

        public AutoRSAConfigBuilder connectTimeoutMs(int connectTimeoutMs) {
            this.connectTimeoutMs = connectTimeoutMs;
            return this;
        }

        public AutoRSAConfigBuilder readTimeoutMs(int readTimeoutMs) {
            this.readTimeoutMs = readTimeoutMs;
            return this;
        }

        public AutoRSAConfigBuilder writeTimeoutMs(int writeTimeoutMs) {
            this.writeTimeoutMs = writeTimeoutMs;
            return this;
        }


        public AutoRSAConfigBuilder mchId(String mchId) {
            this.mchId = mchId;
            return this;
        }

        public AutoRSAConfigBuilder merchantSerialNumber(String merchantSerialNumber) {
            this.merchantSerialNumber = merchantSerialNumber;
            return this;
        }

        public AutoRSAConfigBuilder privateKeyPath(String privateKeyPath) {
            this.privateKeyPath = privateKeyPath;
            return this;
        }

        public AutoRSAConfigBuilder privateKey(String privateKey) {
            this.privateKey = privateKey;
            return this;
        }

        public AutoRSAConfigBuilder encryptKey(String encryptKey) {
            this.encryptKey = encryptKey;
            return this;
        }

        public AutoPlatformCertificateConfig build() {
            if (StringUtils.isEmpty(mchId)) {
                throw new DouyinpayException("mchId不能为空");
            }
            if (StringUtils.isEmpty(merchantSerialNumber)) {
                throw new DouyinpayException("merchantSerialNumber不能为空");
            }
            if (StringUtils.isEmpty(encryptKey)) {
                throw new DouyinpayException("encryptKey不能为空");
            }
            if (StringUtils.isEmpty(privateKey) && StringUtils.isEmpty(privateKeyPath)) {
                throw new DouyinpayException("缺少私钥配置信息");
            }
            AutoPlatformCertificateConfig config = new AutoPlatformCertificateConfig();
            config.setMchId(mchId);
            config.setSignType(Constants.SIGN_TYPE_RSA);
            config.setMerchantSerialNumber(merchantSerialNumber);
            config.setEncryptType(Constants.ENCRYPT_TYPE_AES);
            config.setEncryptKey(encryptKey);
            config.setPrivateKey(privateKey);
            config.setPrivateKeyPath(privateKeyPath);
            config.setConnectTimeout(connectTimeoutMs);
            config.setReadTimeout(readTimeoutMs);
            config.setWriteTimeout(writeTimeoutMs);
            config.okHttpClient = new DefaultHttpClientBuilder().okHttpClient(okHttpClient)
                    .connectTimeoutMs(connectTimeoutMs).readTimeoutMs(readTimeoutMs)
                    .writeTimeoutMs(writeTimeoutMs).build();
            config.setCertificateProvider(
                    new AutoCertificateProvider.Builder()
                            .merchantId(mchId)
                            .signType(Constants.SIGN_TYPE_RSA)
                            .encryptKey(encryptKey)
                            .douyinpayClient(new DefaultDouyinpayClient(mchId, Constants.SIGN_TYPE_RSA, Constants.ENCRYPT_TYPE_AES, config.praticalPrivateKey(), encryptKey, merchantSerialNumber, config.okHttpClient))
                            .build());

            return config;
        }
    }


    /**
     * 实际使用的商户私钥
     *
     * @return
     */
    public String praticalPrivateKey() {
        if (StringUtils.isEmpty(privateKeyPath) && StringUtils.isEmpty(privateKey)) {
            throw new DouyinpayException("缺少私钥配置信息");
        }
        // 优先使用配置的私钥
        if (StringUtils.isNotEmpty(privateKey)) {
            return PemUtil.loadPrivateKeyBase64(privateKey);
        }

        return PemUtil.readPemPrivateKeyBase64(privateKeyPath);

    }


    public String getMchId() {
        return mchId;
    }

    public void setMchId(String mchId) {
        this.mchId = mchId;
    }

    public void setSignType(String signType) {
        this.signType = signType;
    }

    public String getSignType() {
        return signType;
    }

    public String getMerchantSerialNumber() {
        return merchantSerialNumber;
    }

    public void setMerchantSerialNumber(String merchantSerialNumber) {
        this.merchantSerialNumber = merchantSerialNumber;
    }

    public void setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
    }

    public String getPrivateKeyPath() {
        return privateKeyPath;
    }

    public void setPrivateKeyPath(String privateKeyPath) {
        this.privateKeyPath = privateKeyPath;
    }

    public String getEncryptType() {
        return encryptType;
    }

    public void setEncryptType(String encryptType) {
        this.encryptType = encryptType;
    }

    public String getEncryptKey() {
        return encryptKey;
    }

    public void setEncryptKey(String encryptKey) {
        this.encryptKey = encryptKey;
    }

    public Map<String, String> getCustomHeaders() {
        return customHeaders == null ? null : new HashMap<>(customHeaders);
    }

    public void setCustomHeaders(Map<String, String> customHeaders) {
        this.customHeaders = customHeaders == null ? null : new HashMap<>(customHeaders);
    }

    public CertificateProvider getCertificateProvider() {
        return certificateProvider;
    }

    public void setCertificateProvider(CertificateProvider certificateProvider) {
        this.certificateProvider = certificateProvider;
    }

    public OkHttpClient getOkHttpClient() {
        return okHttpClient;
    }

    public int getConnectTimeout() {
        return connectTimeout;
    }

    /**
     * 应答和回调时间戳与本机时间允许的最大偏差，单位：秒，默认 300 秒。
     *
     * @return 最大时间偏差
     */
    public int getMaxClockOffsetSeconds() {
        return maxClockOffsetSeconds;
    }

    /**
     * 设置应答和回调时间戳允许的最大偏差。非正数回退到默认值，不关闭时间校验。
     *
     * @param maxClockOffsetSeconds 最大时间偏差，单位：秒
     */
    public void setMaxClockOffsetSeconds(int maxClockOffsetSeconds) {
        if (maxClockOffsetSeconds <= 0) {
            logger.warn("response and callback timestamp tolerance must be positive; using {} seconds",
                    DEFAULT_MAX_CLOCK_OFFSET_SECONDS);
            this.maxClockOffsetSeconds = DEFAULT_MAX_CLOCK_OFFSET_SECONDS;
            return;
        }
        this.maxClockOffsetSeconds = maxClockOffsetSeconds;
    }

    public void setConnectTimeout(int connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    public int getReadTimeout() {
        return readTimeout;
    }

    public void setReadTimeout(int readTimeout) {
        this.readTimeout = readTimeout;
    }

    public int getWriteTimeout() {
        return writeTimeout;
    }

    public void setWriteTimeout(int writeTimeout) {
        this.writeTimeout = writeTimeout;
    }

}
