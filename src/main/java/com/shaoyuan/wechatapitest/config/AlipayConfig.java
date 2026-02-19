package com.shaoyuan.wechatapitest.config;

import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AlipayConfig {
    @Bean
    public AlipayClient alipayClient() {
        return new DefaultAlipayClient("https://openapi-sandbox.dl.alipaydev.com/gateway.do",
                "9021000159669495",
                "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCAzGPxak4y4UtB8Zuhu9B5r5cG+Thh6fxwJuN/3O1jkXQtOTHBT7ipqEzhB6VTGIb1Dw2wKmW0VdSYvA2U/OEIobH2G4r/uDqIJFEObanQvJhgbTUK3gPTRU1QxgRDKR4FSDRMHqf5/lQZ/jcF1hfZ3YhJAFyVBhBP5GtBItyybugQ2h2A2ychVIlzPBxOcR60k6NFygw2ggfMb+mHtaUWaax1uKoxqbVnZ3udlVaNPWXPWdY9ysRGz9cnhRnjpFh53uL4OqBElXrC3IMpYNBofiGJIjbAcLRRfcN2zABphBo1MoIjYDKxlgYGKAhaQyWk1+07gEzL39RQ6kuj0ErHAgMBAAECggEBAIC9TAzL6FwdK58/hAOWepyXMYur4nqkakoj5PQyfSowAoMNjzkdmYQjkKzBerPjaUpcAJ+c0Un/HOCJ372TQs/g58QK5dYTbJYWTtrwLHRTfq+rmQBCyGoN9GkPdMU4vSQkdvm7DsXoPGI64v63b+G5+HaXoPLoO7fPppFV6mmCx5wD4HlxYb3hWsb5M1K+e+0yWEQmFcgKxnvgt2KNJekJAg0LQdNLywA5P7T94J+zhgsTDmCJGdOhEWw8RgGa5N7C4VoJt0Q00Byuth4fLHMGHgUKlGCevaykad699Cwv0zrBRyyJO+ELcQOtI2st/IXoWBtrziIG1KIpEYYDooECgYEA/4DW1733u+FW0eGaGBDC9OXQ2olV2MHUjy0agsX/WgQfT555PB73zUToqtiUeTBasoq3TPI2pIf3uUqb5FZaRBdgInhZpO0kxzeMUzxCtRrCehJQLkcHLQnUatqurKKcmA5xJxS+gOouE4WHg3a7WxnnvFi+eWVCZKnJAamDYAcCgYEAgQx94ylmLOCp0mhYXJm+yQUdq5GoAGTEHKlDU3JBwmigOXswsYjIqmp8uJoGaWAq7LSLHTC9mxUV/dH6Rj5NO0Q+kx3RzlFq8JK7ND/GLcWgq10ahURZZiiGuy0f7ihAidILQH/PG4IaxrOMInwQqlhlmSvOMD9NBOILQsxnj0ECgYASDvEgXnTb+plATEmv2b9tv7B7QamnoEt9sxpkk8nwesobvn+jGC07fNtU9+nGhvxiEhvSfGwQROvlVLif8tp+ZYiN5yOu3HP1AKASYff1BOcp6ZFxM+P18vPoeXxPB086EAs/T+AHDIYlKxLg38tuLO6MCVmtCtMeekGStIBskQKBgDNRkmZZukYyeZYw5KK+iT5LiIcH/3VYnRyAu0Nd9oSnMsBpGu4e5R3QBxUqO06AbdF/4qqTDXO0qPAtJof0kqX096VtgFe5zPsqfsPCcL8XDlPXTIqeqaaUiy+4PDBrVW75Vnwp12SrEpbeI+Y6zC3RxWVqJC7PnYNJmQzRWIWBAoGAbGwh328ioKIbZ3lByfB7bGgzM6bViO4n9IHsOMquvPA9PnIw+BXaBEZh/MhI6FVUu7Q9pqlFxh5VQBOjYyfsVm/ABDE9O38rB220lelhl4BKRipIwLXS2CmBA3xGllWwK/NpLQXr0Vg6j1lkPCnlTBeEJlbFYK0KddU/nZ/Bhew=",
                "json",
                "utf-8",
                "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA86I6t4V7eCBsz0lLpVDTdDeStd7bU2et9tbk8VD9nY02VGTiDHsUHA3BDO8S7z+GYLf6LULomG3OBHBCTQQIbrMSp2XMumCMMwWd1yMeO1GBPOxoNcqHi1MO9KE9AUn020zkYEl76Q85TiMUPSkq0ocsrpQayw3Sk7twWgAIAxPDSJbnHg0cqcrqv+4moEwcDfgxt3ux/Dq45NivY/bnZsPgoOomUoiAwiPcDM31t0MKAvsZEaGxYs5Z+ZbUbiCMal7ZwpekcTx7T2tsTJJjuwpEZHr7i4UjkvmpsA6Xfj3XJ9v/HGR916UdK1sy9qTK/QN32pQHQ8gqbGjUaThVUQIDAQAB",
                "RSA2");
    }
}
