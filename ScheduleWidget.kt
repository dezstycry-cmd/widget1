package com.fresh.school

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.util.Calendar

class ScheduleWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { update(context, manager, it) }
    }
    companion object {
        fun update(c: Context, manager: AppWidgetManager, id: Int) {
            val day=(Calendar.getInstance().get(Calendar.DAY_OF_WEEK)+5)%7
            val lessons=Store.get(c,day)
            val text=if(lessons.isEmpty()) "На этот день уроков нет" else lessons.take(5).joinToString("\n") { "${it.start}  ${it.name}" }
            val v=RemoteViews(c.packageName,R.layout.schedule_widget)
            v.setTextViewText(R.id.widget_title,"РАСПИСАНИЕ · ${listOf("ПН","ВТ","СР","ЧТ","ПТ","СБ","ВС")[day]}")
            v.setTextViewText(R.id.widget_content,text)
            val intent=Intent(c,MainActivity::class.java)
            val pi=android.app.PendingIntent.getActivity(c,0,intent,android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE)
            v.setOnClickPendingIntent(R.id.widget_root,pi)
            manager.updateAppWidget(id,v)
        }
    }
}
