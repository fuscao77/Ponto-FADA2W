package br.com.fada2w.pontowidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.widget.RemoteViews;

import java.util.List;

public class PontoWidget extends AppWidgetProvider {

    private static final String URL = "https://COLE-AQUI-O-ENDERECO-DO-SEU-APP/";

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_ponto);
            views.setOnClickPendingIntent(R.id.widgetRoot, abrir(context));
            manager.updateAppWidget(id, views);
        }
    }

    private PendingIntent abrir(Context context) {
        Intent alvo = intentoDoApp(context);
        return PendingIntent.getActivity(context, 0, alvo,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    private Intent intentoDoApp(Context context) {
        Intent ver = new Intent(Intent.ACTION_VIEW, Uri.parse(URL));
        try {
            PackageManager pm = context.getPackageManager();
            List<ResolveInfo> lista = pm.queryIntentActivities(ver, 0);
            for (ResolveInfo ri : lista) {
                String pkg = ri.activityInfo.packageName;
                if (pkg != null && pkg.startsWith("org.chromium.webapk")) {
                    Intent app = pm.getLaunchIntentForPackage(pkg);
                    if (app != null) {
                        return app;
                    }
                }
            }
        } catch (Exception e) {
            // se a busca falhar, cai no abre pelo endereco
        }
        return ver;
    }
}
