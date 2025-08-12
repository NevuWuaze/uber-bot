<div style="font-family: Arial, sans-serif; color: #1a1a1a; max-width: 800px; margin: auto; padding: 20px; background: #f9f9f9; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1);">
  <h1 style="color: #007acc; text-align: center;">SmartTrip</h1>
  <h2 style="color: #333; text-align: center; font-weight: normal;">Analizador de Rentabilidad para Conductores de Uber</h2>
  <hr style="border: none; border-top: 2px solid #007acc; margin: 20px 0;">

  <section style="font-size: 16px; line-height: 1.6;">
    <h3 style="color: #007acc;">Descripción General</h3>
    <p>SmartTrip es una aplicación móvil para Android diseñada para ayudar a conductores de Uber a analizar en tiempo real la rentabilidad de los viajes entrantes y decidir si conviene aceptarlos o no. La app calcula indicadores clave como ganancia por hora, ganancia por kilómetro, ganancia neta y porcentaje de rentabilidad, para maximizar ingresos y optimizar el tiempo del conductor.</p>
    <p><strong>⚠ Importante:</strong> SmartTrip no interactúa ni modifica la app de Uber. Solo analiza los datos visibles del viaje y ofrece recomendaciones.</p>
  </section>

  <section style="margin-top: 30px;">
    <h3 style="color: #007acc;">Funcionalidades Principales</h3>
    <ul style="list-style-type: disc; padding-left: 20px;">
      <li><strong>Análisis Automático de Viajes:</strong> Cálculo de ganancia por hora, ganancia por kilómetro, ganancia neta, porcentaje de rentabilidad, incluyendo tiempos y distancias para ir a buscar y llevar al pasajero.</li>
      <li><strong>Parámetros Configurables:</strong> Meta de ganancia por hora, consumo y precio del combustible, y otros costos personalizables.</li>
      <li><strong>Control de Acceso:</strong> Sistema para otorgar acceso temporal a usuarios autorizados, con desactivación automática y gestión sencilla.</li>
      <li><strong>Interfaz y Usabilidad:</strong> Overlay con fondo negro semitransparente, texto azul legible, indicadores visuales en verde y rojo, panel para modificar parámetros, historial detallado y resúmenes.</li>
    </ul>
  </section>

  <section style="margin-top: 30px;">
    <h3 style="color: #007acc;">Instalación</h3>
    <p>Para instalar y configurar <strong>SmartTrip</strong>, sigue estos pasos detallados y recomendaciones para un proceso óptimo:</p>
    <ol style="padding-left: 20px; font-size: 15px; line-height: 1.5; color: #333;">
      <li><strong>Descarga del APK o código fuente:</strong> Obtén el archivo APK desde la fuente oficial o clona el repositorio para compilarlo tú mismo usando Android Studio.</li>
      <li><strong>Permitir instalaciones externas:</strong> En tu dispositivo Android, activa la opción para instalar aplicaciones de fuentes desconocidas. Puedes encontrar esta opción en <em>Configuración &gt; Seguridad</em> o <em>Aplicaciones</em>, según tu versión de Android.</li>
      <li><strong>Instalación de la aplicación:</strong> Ejecuta el APK descargado para instalar la app o compílala y ejecútala desde Android Studio en tu dispositivo o emulador.</li>
      <li><strong>Conceder permisos esenciales:</strong> Al iniciar SmartTrip, concede permisos para acceso a notificaciones y para mostrar contenido sobre otras aplicaciones (overlay). Estos permisos son imprescindibles para que la app funcione correctamente.</li>
      <li><strong>Configuración inicial:</strong> Ingresa parámetros personalizados como consumo de combustible, precio por litro, costos adicionales y metas de ganancia por hora para obtener cálculos ajustados a tu realidad.</li>
      <li><strong>¡Listo para usar!</strong> La aplicación analizará automáticamente cada notificación de viaje Uber y mostrará métricas clave para ayudarte a decidir si aceptar o rechazar un viaje.</li>
    </ol>
    <p style="margin-top: 15px; font-size: 14px; color: #555;">
      <strong>Consejos y requisitos:</strong><br>
      • Requiere Android 8.0 (API 26) o superior.<br>
      • Si compilas el proyecto, utiliza Android Studio versión 2022 o más reciente.<br>
      • En caso de rechazar permisos, puedes otorgarlos manualmente desde <em>Ajustes &gt; Aplicaciones &gt; SmartTrip &gt; Permisos</em>.<br>
      • Asegúrate de contar con conexión a internet para descargar el APK o las dependencias al compilar.
    </p>
  </section>

  <section style="margin-top: 30px;">
    <h3 style="color: #007acc;">Uso</h3>
    <p>Al recibir una notificación de viaje de Uber, SmartTrip analiza los datos y muestra un overlay con las métricas clave. Usa esta información para decidir rápidamente si aceptar o rechazar el viaje. Además, puedes acceder al historial y configuración desde la app para gestionar parámetros y usuarios autorizados.</p>
  </section>

  <section style="margin-top: 30px;">
    <h3 style="color: #007acc;">Desarrollo</h3>
    <ul style="list-style-type: disc; padding-left: 20px;">
      <li>Desarrollada en Kotlin con arquitectura MVVM para fácil mantenimiento.</li>
      <li>Base de datos local Room para historial y control de acceso.</li>
      <li>Pruebas unitarias para lógica de cálculo y funcionalidades críticas.</li>
    </ul>
  </section>

  <section style="margin-top: 30px;">
    <h3 style="color: #007acc;">Privacidad y Legalidad</h3>
    <ul style="list-style-type: disc; padding-left: 20px;">
      <li>No se recopilan ni transmiten datos personales fuera del dispositivo.</li>
      <li>El uso de datos de ubicación es local y con consentimiento.</li>
      <li>Cumple con las políticas de Uber al no modificar ni interferir con su app.</li>
      <li>Solicita permisos claros y maneja rechazos sin afectar la funcionalidad.</li>
    </ul>
  </section>

  <section style="margin-top: 30px;">
    <h3 style="color: #007acc;">Soporte</h3>
    <p>Para reportar problemas, solicitar funciones o contribuir, contacte al desarrollador o abra un issue en el repositorio.</p>
  </section>

  <footer style="text-align: center; margin-top: 40px; color: #666;">
    <p><em>SmartTrip es una herramienta profesional y avanzada para maximizar la rentabilidad de los conductores de Uber, diseñada para ser segura, eficiente y fácil de usar.</em></p>
  </footer>
</div>
