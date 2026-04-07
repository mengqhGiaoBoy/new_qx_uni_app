import { openBlock, createElementBlock, createElementVNode } from "vue";
import { _ as _export_sfc } from "../../../_plugin-vue_export-helper.js";
const _style_0 = { "container": { "": { "flex": 1, "justifyContent": "center", "alignItems": "center", "backgroundColor": "#f8f8f8" } }, "hello-world": { "": { "justifyContent": "center", "alignItems": "center" } }, "hello-text": { "": { "fontSize": "48rpx", "fontWeight": "bold", "color": "#007AFF" } } };
const _sfc_main = {
  data() {
    return {};
  },
  methods: {}
};
function _sfc_render(_ctx, _cache, $props, $setup, $data, $options) {
  return openBlock(), createElementBlock("scroll-view", {
    scrollY: true,
    showScrollbar: true,
    enableBackToTop: true,
    bubble: "true",
    style: { flexDirection: "column" }
  }, [
    createElementVNode("view", { class: "container" }, [
      createElementVNode("view", { class: "hello-world" }, [
        createElementVNode("u-text", { class: "hello-text" }, "Hello World")
      ])
    ])
  ]);
}
const index = /* @__PURE__ */ _export_sfc(_sfc_main, [["render", _sfc_render], ["styles", [_style_0]], ["__file", "C:/Users/mengqh/HBuilderProjects/new_qx_uni_app/pages/tabBar/index/index.nvue"]]);
export {
  index as default
};
