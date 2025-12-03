package ir.company.wearapp.presentation.services

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.RingtoneManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.annotation.RequiresPermission
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import ir.company.wearapp.R

@RequiresPermission(Manifest.permission.VIBRATE)
fun triggerWearAlarm(context: Context) {
    // ویبره
    val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        vibrator.vibrate(
            VibrationEffect.createOneShot(
                800, // مدت ویبره
                VibrationEffect.DEFAULT_AMPLITUDE
            )
        )
    } else {
        vibrator.vibrate(800)
    }

    // پخش صدا
    val alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
    val ringtone = RingtoneManager.getRingtone(context, alarmSound)
    ringtone.play()

    // اعلان (نوتیفیکیشن) برای Wear OS
    val notification = NotificationCompat.Builder(context, "alarm_channel")
        .setContentTitle("Alarm")
        .setContentText("Time is up!")
        .setSmallIcon(R.drawable.ic_launcher_foreground)
        .setVibrate(longArrayOf(0, 800))
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .build()

    val manager = NotificationManagerCompat.from(context)
    if (ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.POST_NOTIFICATIONS
        ) != PackageManager.PERMISSION_GRANTED
    ) {
        // TODO: Consider calling
        //    ActivityCompat#requestPermissions
        // here to request the missing permissions, and then overriding
        //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
        //                                          int[] grantResults)
        // to handle the case where the user grants the permission. See the documentation
        // for ActivityCompat#requestPermissions for more details.
        return
    }
    manager.notify(1234, notification)
}
