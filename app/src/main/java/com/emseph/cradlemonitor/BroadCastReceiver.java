//package com.emseph.cradlemonitor;
//
//import android.content.BroadcastReceiver;
//import android.content.Context;
//import android.content.Intent;
//import android.os.Build;
//
//public class BroadCastReceiver extends BroadcastReceiver {
//    @Override
//    public void onReceive(Context context, Intent intent) {
//        Intent serviceIntent = new Intent(context, MainActivityService.class);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            context.startForegroundService(serviceIntent);
//        }else{
//            context.startService(serviceIntent);
//        }
////        if (intent.getAction() != null && intent.getAction().equals(Intent.ACTION_BOOT_COMPLETED)) {
////            context.startService(serviceIntent);
////        }
//    }
//}
