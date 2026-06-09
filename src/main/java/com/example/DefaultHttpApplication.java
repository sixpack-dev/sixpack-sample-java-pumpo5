package com.example;

import dev.pumpo5.core.webdriver.Capability;
import dev.pumpo5.core.webdriver.ValueType;
import dev.pumpo5.remote.http.HttpApplication;


@Capability(key = "browserName", value = "pn5-driver8")
@Capability(key = "pn5:manualSession", value = "true", type = ValueType.BOOLEAN)
public interface DefaultHttpApplication extends HttpApplication {
}
