package com.wawu.common.annotation.IOC.component.test;

import com.wawu.common.annotation.IOC.component.RestController;

/**
 * 这里本意是想测试多层嵌套下的@Component是否能够识别到
 */
@RestController
public @interface TestMulComponent {
}
