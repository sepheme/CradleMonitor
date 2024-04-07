package com.emseph.cradlemonitor;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageButton;

import com.firebase.client.DataSnapshot;
import com.firebase.client.Firebase;
import com.firebase.client.FirebaseError;
import com.firebase.client.ValueEventListener;
import com.google.firebase.database.DatabaseReference;

public class ListenerBtnClick {
    static GeneralFunctions generalFunctions = new GeneralFunctions();

    public static class ClickFan implements OnClickListener {
        private Firebase fanValue;
        private DatabaseReference databaseReference;

        public ClickFan(Firebase firebase, DatabaseReference databaseReference) {
            this.fanValue = firebase;
            this.databaseReference = databaseReference;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            fanValue.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String value = dataSnapshot.getValue().toString();
                    if (value.equals("0")) {
                        databaseReference.child("motor/fan").setValue("1");

                    } else if (value.equals("1")) {
                        databaseReference.child("motor/fan").setValue("0");
                    }
                }

                @Override
                public void onCancelled(FirebaseError firebaseError) {

                }
            });
        }
    }

    public static class ClickMotor implements OnClickListener {
        private Firebase motorValue;
        private DatabaseReference databaseReference;

        public ClickMotor(Firebase firebase, DatabaseReference databaseReference) {
            this.motorValue = firebase;
            this.databaseReference = databaseReference;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            motorValue.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String value = dataSnapshot.getValue().toString();
                    if (value.equals("0")) {
                        databaseReference.child("motor/crib").setValue("1");
                    } else if (value.equals("1")) {
                        databaseReference.child("motor/crib").setValue("0");
                    }
                }

                @Override
                public void onCancelled(FirebaseError firebaseError) {
                }
            });
        }
    }

    public static class ClickNet implements OnClickListener {
        private Firebase netValue;
        private DatabaseReference databaseReference;

        public ClickNet(Firebase firebase, DatabaseReference databaseReference) {
            this.netValue = firebase;
            this.databaseReference = databaseReference;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            netValue.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String value = dataSnapshot.getValue().toString();
                    if (value.equals("0")) {
                        databaseReference.child("motor/net").setValue("1");
                    } else if (value.equals("1")) {
                        databaseReference.child("motor/net").setValue("0");
                    }
                }

                @Override
                public void onCancelled(FirebaseError firebaseError) {

                }
            });
        }
    }

    //    MP3 Button Actions START

    public static class ClickPlay implements OnClickListener {
        private Firebase valuePlay;
        private DatabaseReference databaseReference;

        public ClickPlay(DatabaseReference databaseReference, Firebase firebase) {
            this.databaseReference = databaseReference;
            this.valuePlay = firebase;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            valuePlay.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String value = dataSnapshot.getValue().toString();
                    if (value.equals("Paused")) {

                        databaseReference.child("music/buffer/command").setValue("p");
                    } else if (value.equals("Playing")) {
                        databaseReference.child("music/buffer/command").setValue("P");
                    }
                }

                @Override
                public void onCancelled(FirebaseError firebaseError) {

                }
            });
        }
    }

    public static class ClickLoop implements OnClickListener {
        private DatabaseReference databaseReference;
        private Firebase valueLoop;

        public ClickLoop(DatabaseReference databaseReference, Firebase firebase) {
            this.databaseReference = databaseReference;
            this.valueLoop = firebase;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            valueLoop.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String value = dataSnapshot.getValue().toString();
                    if (value.equals("0")) {

                        databaseReference.child("music/buffer/command").setValue("s");
                    } else {
                        databaseReference.child("music/buffer/command").setValue("k");
                    }
                }

                @Override
                public void onCancelled(FirebaseError firebaseError) {

                }
            });
        }
    }

    public static class ClickNext implements OnClickListener {
        DatabaseReference databaseReference;

        public ClickNext(DatabaseReference databaseReference) {
            this.databaseReference = databaseReference;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            databaseReference.child("music/buffer/command").setValue(">");
        }
    }

    public static class ClickPrev implements OnClickListener {
        DatabaseReference databaseReference;

        public ClickPrev(DatabaseReference databaseReference) {
            this.databaseReference = databaseReference;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            databaseReference.child("music/buffer/command").setValue("<");
        }
    }

    public static class ClickReset implements OnClickListener {
        DatabaseReference databaseReference;
        ImageButton btnMPlay, btnMNext, btnMPrev, btnMLoop;
        GeneralFunctions generalFunctions;

        public ClickReset(DatabaseReference databaseReference, GeneralFunctions generalFunctions) {
            this.databaseReference = databaseReference;
            this.generalFunctions = generalFunctions;
        }

        @Override
        public void onClick(View view) {
            generalFunctions.disableBtn((ImageButton) view);
            databaseReference.child("music/buffer/command").setValue("r");
            generalFunctions.disableBtn(MainActivity.btnMLoop);
            generalFunctions.disableBtn(MainActivity.btnMPlay);
            generalFunctions.disableBtn(MainActivity.btnMPrev);
            generalFunctions.disableBtn(MainActivity.btnMNext);
        }
    }

}
