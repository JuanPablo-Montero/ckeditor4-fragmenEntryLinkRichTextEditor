(function () {
	'use strict';

	if (typeof AlloyEditor === 'undefined' || typeof AlloyEditor.React === 'undefined') {
		return;
	}

	var React = AlloyEditor.React;

	function createBridgeButton(key, commandName, iconElement, title) {
		function BridgeButton(props) {
			function handleClick() {
				props.editor.get('nativeEditor').execCommand(commandName);
			}

			return React.createElement(
				'button',
				{className: 'ae-button', onClick: handleClick, title: title},
				iconElement
			);
		}

		BridgeButton.key = key;
		BridgeButton.displayName = 'Button' + key.charAt(0).toUpperCase() + key.slice(1);

		return BridgeButton;
	}

	function register(key, commandName, iconElement, title) {
		var btn = createBridgeButton(key, commandName, iconElement, title);

		AlloyEditor.Buttons[key] = btn;
		AlloyEditor.registerBridgeButton(btn, key);
	}

	function imgIcon(src) {
		return React.createElement('img', {src: src, style: {width: '16px', height: '16px'}});
	}

	function svgIcon(clayIcon) {
		return React.createElement(
			'svg',
			{'aria-hidden': 'true', focusable: 'false', style: {fill: 'white', width: '16px', height: '16px'}},
			React.createElement('use', {href: '/o/classic-theme/images/clay/icons.svg#' + clayIcon})
		);
	}

	register('sourceDialog', 'sourcedialog', svgIcon('code'), 'Source');

	var link = document.createElement('link');
	link.rel = 'stylesheet';
	link.href = '/o/ckeditor-custom-plugins/css/custom-dialogs.css';
	document.head.appendChild(link);
})();
