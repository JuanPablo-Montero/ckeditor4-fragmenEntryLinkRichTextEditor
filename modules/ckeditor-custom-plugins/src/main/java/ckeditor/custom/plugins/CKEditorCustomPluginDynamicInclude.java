package ckeditor.custom.plugins;

import com.liferay.portal.kernel.servlet.taglib.DynamicInclude;
import com.liferay.portal.kernel.util.StreamUtil;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;

@Component(immediate = true, service = DynamicInclude.class)
public class CKEditorCustomPluginDynamicInclude implements DynamicInclude {

	@Override
	public void include(
			HttpServletRequest request, HttpServletResponse response,
			String key)
		throws IOException {

		Bundle bundle = _bundleContext.getBundle();

		/*URL entryURLMonetary = bundle.getEntry(
			JS_RESOURCES + "/monetary-plugin.js");
		URL entryURLDate = bundle.getEntry(JS_RESOURCES + "/date-plugin.js");
		URL entryURLDocument = bundle.getEntry(
			JS_RESOURCES + "/legal-doc-plugin.js");*/
		URL entryURLSourceDialog = bundle.getEntry(
			JS_RESOURCES + "/sourcedialog-plugin.js");
		URL entryURLAlloyEditorButtons = bundle.getEntry(
			JS_RESOURCES + "/alloyeditor-buttons.js");

		boolean wrapInScriptTag = key.contains("additionalResources");

		OutputStream outputStream = response.getOutputStream();

		if (wrapInScriptTag) {
			outputStream.write("<script>".getBytes(StandardCharsets.UTF_8));
		}

		/*StreamUtil.transfer(entryURLMonetary.openStream(), outputStream, false);
		StreamUtil.transfer(entryURLDate.openStream(), outputStream, false);
		StreamUtil.transfer(entryURLDocument.openStream(), outputStream, false);*/
		StreamUtil.transfer(entryURLSourceDialog.openStream(), outputStream, false);
		StreamUtil.transfer(
			entryURLAlloyEditorButtons.openStream(), outputStream, false);

		if (wrapInScriptTag) {
			outputStream.write("</script>".getBytes(StandardCharsets.UTF_8));
		}
	}

	@Override
	public void register(DynamicIncludeRegistry dynamicIncludeRegistry) {
		dynamicIncludeRegistry.register(
			"com.liferay.frontend.editor.alloyeditor.web#alloyeditor#additionalResources");
	}

	@Activate
	protected void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;
	}

	private static final String JS_RESOURCES = "/META-INF/resources/js";

	private BundleContext _bundleContext;

}
