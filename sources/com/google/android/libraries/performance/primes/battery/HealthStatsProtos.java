package com.google.android.libraries.performance.primes.battery;

import android.os.health.HealthStats;
import android.os.health.TimerStat;
import com.google.android.libraries.performance.primes.battery.HashingNameSanitizer;
import com.google.protobuf.MessageLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import logs.proto.wireless.performance.mobile.BatteryMetric;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class HealthStatsProtos {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class ProtoStatsOps<S, P extends MessageLite> {
        abstract P convert(String name, S stats);

        abstract String nameOf(P val);

        abstract P subtract(P a2, P b);

        private ProtoStatsOps() {
        }

        P find(List<P> vals, String name) {
            for (P p : vals) {
                if (name.equals(nameOf(p))) {
                    return p;
                }
            }
            return null;
        }

        List<P> subtract(List<P> a2, List<P> b) {
            if (a2.isEmpty()) {
                return a2;
            }
            ArrayList arrayList = new ArrayList();
            for (P p : a2) {
                P subtract = subtract(p, find(b, nameOf(p)));
                if (subtract != null) {
                    arrayList.add(subtract);
                }
            }
            return arrayList;
        }

        List<P> convert(Map<String, S> statsMap) {
            P convert;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, S> entry : statsMap.entrySet()) {
                if (entry.getValue() != null && (convert = convert(entry.getKey(), entry.getValue())) != null) {
                    arrayList.add(convert);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CounterOps extends ProtoStatsOps<Long, BatteryMetric.Counter> {
        private static final CounterOps INSTANCE = new CounterOps();

        private CounterOps() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.Counter subtract(BatteryMetric.Counter a2, BatteryMetric.Counter b) {
            return HealthStatsProtos.subtract(a2, b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public String nameOf(BatteryMetric.Counter val) {
            return val.getName().getUnhashedName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.Counter convert(String name, Long value) {
            return HealthStatsProtos.counter(name, value.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TimerOps extends ProtoStatsOps<TimerStat, BatteryMetric.Timer> {
        private static final TimerOps INSTANCE = new TimerOps();

        private TimerOps() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.Timer convert(String name, TimerStat timerStat) {
            return HealthStatsProtos.timer(name, timerStat);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.Timer subtract(BatteryMetric.Timer a2, BatteryMetric.Timer b) {
            return HealthStatsProtos.subtract(a2, b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public String nameOf(BatteryMetric.Timer val) {
            if (val.getName().hasUnhashedName()) {
                return val.getName().getUnhashedName();
            }
            return Long.toHexString(val.getName().getHash());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PackageHealthProtoOps extends ProtoStatsOps<HealthStats, BatteryMetric.PackageHealthProto> {
        private static final PackageHealthProtoOps INSTANCE = new PackageHealthProtoOps();

        private PackageHealthProtoOps() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.PackageHealthProto convert(String name, HealthStats stats) {
            return HealthStatsProtos.packageHealthProto(name, stats);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.PackageHealthProto subtract(BatteryMetric.PackageHealthProto a2, BatteryMetric.PackageHealthProto b) {
            return HealthStatsProtos.subtract(a2, b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public String nameOf(BatteryMetric.PackageHealthProto val) {
            return val.getName().getUnhashedName();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ProcessHealthProtoOps extends ProtoStatsOps<HealthStats, BatteryMetric.ProcessHealthProto> {
        private static final ProcessHealthProtoOps INSTANCE = new ProcessHealthProtoOps();

        private ProcessHealthProtoOps() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.ProcessHealthProto convert(String name, HealthStats stats) {
            return HealthStatsProtos.processHealthProto(name, stats);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.ProcessHealthProto subtract(BatteryMetric.ProcessHealthProto a2, BatteryMetric.ProcessHealthProto b) {
            return HealthStatsProtos.subtract(a2, b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public String nameOf(BatteryMetric.ProcessHealthProto val) {
            return val.getName().getUnhashedName();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ServiceHealthProtoOps extends ProtoStatsOps<HealthStats, BatteryMetric.ServiceHealthProto> {
        private static final ServiceHealthProtoOps INSTANCE = new ServiceHealthProtoOps();

        private ServiceHealthProtoOps() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.ServiceHealthProto convert(String name, HealthStats stats) {
            return HealthStatsProtos.serviceHealthProto(name, stats);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public BatteryMetric.ServiceHealthProto subtract(BatteryMetric.ServiceHealthProto a2, BatteryMetric.ServiceHealthProto b) {
            return HealthStatsProtos.subtract(a2, b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.performance.primes.battery.HealthStatsProtos.ProtoStatsOps
        public String nameOf(BatteryMetric.ServiceHealthProto val) {
            return val.getName().getUnhashedName();
        }
    }

    private static BatteryMetric.HashedString hashedString(String name) {
        return BatteryMetric.HashedString.newBuilder().setUnhashedName(name).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BatteryMetric.Timer timer(String name, TimerStat timer) {
        BatteryMetric.Timer.Builder durationMs = BatteryMetric.Timer.newBuilder().setCount(timer.getCount()).setDurationMs(timer.getTime());
        if (durationMs.getCount() < 0) {
            durationMs.setCount(0);
        }
        if (name != null) {
            durationMs.setName(hashedString(name));
        }
        if (durationMs.getCount() == 0 && durationMs.getDurationMs() == 0) {
            return null;
        }
        return durationMs.build();
    }

    static BatteryMetric.Timer subtract(BatteryMetric.Timer a2, BatteryMetric.Timer b) {
        if (a2 == null || b == null) {
            return a2;
        }
        int count = a2.getCount() - b.getCount();
        long durationMs = a2.getDurationMs() - b.getDurationMs();
        if (count == 0 && durationMs == 0) {
            return null;
        }
        return BatteryMetric.Timer.newBuilder().setName(a2.getName()).setCount(count).setDurationMs(durationMs).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BatteryMetric.Counter counter(String name, int count) {
        if (count == 0) {
            return null;
        }
        BatteryMetric.Counter.Builder count2 = BatteryMetric.Counter.newBuilder().setCount(count);
        if (name != null) {
            count2.setName(hashedString(name));
        }
        return count2.build();
    }

    static BatteryMetric.Counter subtract(BatteryMetric.Counter a2, BatteryMetric.Counter b) {
        if (a2 == null || b == null) {
            return a2;
        }
        if (a2.hasCount()) {
            BatteryMetric.Counter.Builder name = BatteryMetric.Counter.newBuilder().setName(a2.getName());
            int count = a2.getCount() - b.getCount();
            if (count == 0) {
                return null;
            }
            return name.setCount(count).build();
        }
        return null;
    }

    static BatteryMetric.ProcessHealthProto processHealthProto(String name, HealthStats stats) {
        BatteryMetric.ProcessHealthProto.Builder newBuilder = BatteryMetric.ProcessHealthProto.newBuilder();
        long measurement = getMeasurement(stats, 30001);
        if (measurement != 0) {
            newBuilder.setUserTimeMs(measurement);
        }
        long measurement2 = getMeasurement(stats, 30002);
        if (measurement2 != 0) {
            newBuilder.setSystemTimeMs(measurement2);
        }
        long measurement3 = getMeasurement(stats, 30003);
        if (measurement3 != 0) {
            newBuilder.setStartsCount(measurement3);
        }
        long measurement4 = getMeasurement(stats, 30004);
        if (measurement4 != 0) {
            newBuilder.setCrashesCount(measurement4);
        }
        long measurement5 = getMeasurement(stats, 30005);
        if (measurement5 != 0) {
            newBuilder.setAnrCount(measurement5);
        }
        long measurement6 = getMeasurement(stats, 30006);
        if (measurement6 != 0) {
            newBuilder.setForegroundMs(measurement6);
        }
        if (name != null) {
            newBuilder.setName(hashedString(name));
        }
        BatteryMetric.ProcessHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static BatteryMetric.ProcessHealthProto subtract(BatteryMetric.ProcessHealthProto a2, BatteryMetric.ProcessHealthProto b) {
        if (a2 == null || b == null) {
            return a2;
        }
        BatteryMetric.ProcessHealthProto.Builder newBuilder = BatteryMetric.ProcessHealthProto.newBuilder();
        if (a2.hasUserTimeMs()) {
            long userTimeMs = a2.getUserTimeMs() - b.getUserTimeMs();
            if (userTimeMs != 0) {
                newBuilder.setUserTimeMs(userTimeMs);
            }
        }
        if (a2.hasSystemTimeMs()) {
            long systemTimeMs = a2.getSystemTimeMs() - b.getSystemTimeMs();
            if (systemTimeMs != 0) {
                newBuilder.setSystemTimeMs(systemTimeMs);
            }
        }
        if (a2.hasStartsCount()) {
            long startsCount = a2.getStartsCount() - b.getStartsCount();
            if (startsCount != 0) {
                newBuilder.setStartsCount(startsCount);
            }
        }
        if (a2.hasCrashesCount()) {
            long crashesCount = a2.getCrashesCount() - b.getCrashesCount();
            if (crashesCount != 0) {
                newBuilder.setCrashesCount(crashesCount);
            }
        }
        if (a2.hasAnrCount()) {
            long anrCount = a2.getAnrCount() - b.getAnrCount();
            if (anrCount != 0) {
                newBuilder.setAnrCount(anrCount);
            }
        }
        if (a2.hasForegroundMs()) {
            long foregroundMs = a2.getForegroundMs() - b.getForegroundMs();
            if (foregroundMs != 0) {
                newBuilder.setForegroundMs(foregroundMs);
            }
        }
        newBuilder.setName(a2.getName());
        BatteryMetric.ProcessHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static boolean isZero(BatteryMetric.ProcessHealthProto proto) {
        return proto == null || (proto.getUserTimeMs() <= 0 && proto.getSystemTimeMs() <= 0 && proto.getStartsCount() <= 0 && proto.getCrashesCount() <= 0 && proto.getAnrCount() <= 0 && proto.getForegroundMs() <= 0);
    }

    static BatteryMetric.PackageHealthProto packageHealthProto(String name, HealthStats stats) {
        BatteryMetric.PackageHealthProto.Builder newBuilder = BatteryMetric.PackageHealthProto.newBuilder();
        newBuilder.addAllStatsServices(ServiceHealthProtoOps.INSTANCE.convert(getStatsMap(stats, 40001)));
        newBuilder.addAllWakeupAlarmsCount(CounterOps.INSTANCE.convert(getMeasurementsMap(stats, 40002)));
        if (name != null) {
            newBuilder.setName(hashedString(name));
        }
        BatteryMetric.PackageHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static BatteryMetric.PackageHealthProto subtract(BatteryMetric.PackageHealthProto a2, BatteryMetric.PackageHealthProto b) {
        if (a2 == null || b == null) {
            return a2;
        }
        BatteryMetric.PackageHealthProto.Builder newBuilder = BatteryMetric.PackageHealthProto.newBuilder();
        newBuilder.addAllStatsServices(ServiceHealthProtoOps.INSTANCE.subtract(a2.getStatsServicesList(), b.getStatsServicesList()));
        newBuilder.addAllWakeupAlarmsCount(CounterOps.INSTANCE.subtract(a2.getWakeupAlarmsCountList(), b.getWakeupAlarmsCountList()));
        newBuilder.setName(a2.getName());
        BatteryMetric.PackageHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static boolean isZero(BatteryMetric.PackageHealthProto proto) {
        return proto == null || (proto.getStatsServicesCount() == 0 && proto.getWakeupAlarmsCountCount() == 0);
    }

    static BatteryMetric.ServiceHealthProto serviceHealthProto(String name, HealthStats stats) {
        BatteryMetric.ServiceHealthProto.Builder newBuilder = BatteryMetric.ServiceHealthProto.newBuilder();
        int measurement = (int) getMeasurement(stats, 50001);
        if (measurement != 0) {
            newBuilder.setStartServiceCount(measurement);
        }
        int measurement2 = (int) getMeasurement(stats, 50002);
        if (measurement2 != 0) {
            newBuilder.setLaunchCount(measurement2);
        }
        if (name != null) {
            newBuilder.setName(hashedString(name));
        }
        BatteryMetric.ServiceHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static BatteryMetric.ServiceHealthProto subtract(BatteryMetric.ServiceHealthProto a2, BatteryMetric.ServiceHealthProto b) {
        int launchCount;
        int startServiceCount;
        if (a2 == null || b == null) {
            return a2;
        }
        BatteryMetric.ServiceHealthProto.Builder newBuilder = BatteryMetric.ServiceHealthProto.newBuilder();
        if (a2.hasStartServiceCount() && (startServiceCount = a2.getStartServiceCount() - b.getStartServiceCount()) != 0) {
            newBuilder.setStartServiceCount(startServiceCount);
        }
        if (a2.hasLaunchCount() && (launchCount = a2.getLaunchCount() - b.getLaunchCount()) != 0) {
            newBuilder.setLaunchCount(launchCount);
        }
        newBuilder.setName(a2.getName());
        BatteryMetric.ServiceHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static boolean isZero(BatteryMetric.ServiceHealthProto proto) {
        return proto == null || (((long) proto.getStartServiceCount()) <= 0 && ((long) proto.getLaunchCount()) <= 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BatteryMetric.UidHealthProto convert(HealthStats stats) {
        BatteryMetric.UidHealthProto.Builder newBuilder = BatteryMetric.UidHealthProto.newBuilder();
        long measurement = getMeasurement(stats, 10001);
        if (measurement != 0) {
            newBuilder.setRealtimeBatteryMs(measurement);
        }
        long measurement2 = getMeasurement(stats, 10002);
        if (measurement2 != 0) {
            newBuilder.setUptimeBatteryMs(measurement2);
        }
        long measurement3 = getMeasurement(stats, 10003);
        if (measurement3 != 0) {
            newBuilder.setRealtimeScreenOffBatteryMs(measurement3);
        }
        long measurement4 = getMeasurement(stats, 10004);
        if (measurement4 != 0) {
            newBuilder.setUptimeScreenOffBatteryMs(measurement4);
        }
        newBuilder.addAllWakelocksFull(getTimers(stats, 10005));
        newBuilder.addAllWakelocksPartial(getTimers(stats, 10006));
        newBuilder.addAllWakelocksWindow(getTimers(stats, 10007));
        newBuilder.addAllWakelocksDraw(getTimers(stats, 10008));
        newBuilder.addAllSyncs(getTimers(stats, 10009));
        newBuilder.addAllJobs(getTimers(stats, 10010));
        BatteryMetric.Timer timer = getTimer(stats, 10011);
        if (timer != null) {
            newBuilder.setGpsSensor(timer);
        }
        newBuilder.addAllSensors(getTimers(stats, 10012));
        newBuilder.addAllStatsProcesses(ProcessHealthProtoOps.INSTANCE.convert(getStatsMap(stats, 10014)));
        newBuilder.addAllStatsPackages(PackageHealthProtoOps.INSTANCE.convert(getStatsMap(stats, 10015)));
        long measurement5 = getMeasurement(stats, 10016);
        if (measurement5 != 0) {
            newBuilder.setWifiIdleMs(measurement5);
        }
        long measurement6 = getMeasurement(stats, 10017);
        if (measurement6 != 0) {
            newBuilder.setWifiRxMs(measurement6);
        }
        long measurement7 = getMeasurement(stats, 10018);
        if (measurement7 != 0) {
            newBuilder.setWifiTxMs(measurement7);
        }
        long measurement8 = getMeasurement(stats, 10019);
        if (measurement8 != 0) {
            newBuilder.setWifiPowerMams(measurement8);
        }
        long measurement9 = getMeasurement(stats, 10020);
        if (measurement9 != 0) {
            newBuilder.setBluetoothIdleMs(measurement9);
        }
        long measurement10 = getMeasurement(stats, 10021);
        if (measurement10 != 0) {
            newBuilder.setBluetoothRxMs(measurement10);
        }
        long measurement11 = getMeasurement(stats, 10022);
        if (measurement11 != 0) {
            newBuilder.setBluetoothTxMs(measurement11);
        }
        long measurement12 = getMeasurement(stats, 10023);
        if (measurement12 != 0) {
            newBuilder.setBluetoothPowerMams(measurement12);
        }
        long measurement13 = getMeasurement(stats, 10024);
        if (measurement13 != 0) {
            newBuilder.setMobileIdleMs(measurement13);
        }
        long measurement14 = getMeasurement(stats, 10025);
        if (measurement14 != 0) {
            newBuilder.setMobileRxMs(measurement14);
        }
        long measurement15 = getMeasurement(stats, 10026);
        if (measurement15 != 0) {
            newBuilder.setMobileTxMs(measurement15);
        }
        long measurement16 = getMeasurement(stats, 10027);
        if (measurement16 != 0) {
            newBuilder.setMobilePowerMams(measurement16);
        }
        long measurement17 = getMeasurement(stats, 10028);
        if (measurement17 != 0) {
            newBuilder.setWifiRunningMs(measurement17);
        }
        long measurement18 = getMeasurement(stats, 10029);
        if (measurement18 != 0) {
            newBuilder.setWifiFullLockMs(measurement18);
        }
        BatteryMetric.Timer timer2 = getTimer(stats, 10030);
        if (timer2 != null) {
            newBuilder.setWifiScan(timer2);
        }
        long measurement19 = getMeasurement(stats, 10031);
        if (measurement19 != 0) {
            newBuilder.setWifiMulticastMs(measurement19);
        }
        BatteryMetric.Timer timer3 = getTimer(stats, 10032);
        if (timer3 != null) {
            newBuilder.setAudio(timer3);
        }
        BatteryMetric.Timer timer4 = getTimer(stats, 10033);
        if (timer4 != null) {
            newBuilder.setVideo(timer4);
        }
        BatteryMetric.Timer timer5 = getTimer(stats, 10034);
        if (timer5 != null) {
            newBuilder.setFlashlight(timer5);
        }
        BatteryMetric.Timer timer6 = getTimer(stats, 10035);
        if (timer6 != null) {
            newBuilder.setCamera(timer6);
        }
        BatteryMetric.Timer timer7 = getTimer(stats, 10036);
        if (timer7 != null) {
            newBuilder.setForegroundActivity(timer7);
        }
        BatteryMetric.Timer timer8 = getTimer(stats, 10037);
        if (timer8 != null) {
            newBuilder.setBluetoothScan(timer8);
        }
        BatteryMetric.Timer timer9 = getTimer(stats, 10038);
        if (timer9 != null) {
            newBuilder.setProcessStateTopMs(timer9);
        }
        BatteryMetric.Timer timer10 = getTimer(stats, 10039);
        if (timer10 != null) {
            newBuilder.setProcessStateForegroundServiceMs(timer10);
        }
        BatteryMetric.Timer timer11 = getTimer(stats, 10040);
        if (timer11 != null) {
            newBuilder.setProcessStateTopSleepingMs(timer11);
        }
        BatteryMetric.Timer timer12 = getTimer(stats, 10041);
        if (timer12 != null) {
            newBuilder.setProcessStateForegroundMs(timer12);
        }
        BatteryMetric.Timer timer13 = getTimer(stats, 10042);
        if (timer13 != null) {
            newBuilder.setProcessStateBackgroundMs(timer13);
        }
        BatteryMetric.Timer timer14 = getTimer(stats, 10043);
        if (timer14 != null) {
            newBuilder.setProcessStateCachedMs(timer14);
        }
        BatteryMetric.Timer timer15 = getTimer(stats, 10044);
        if (timer15 != null) {
            newBuilder.setVibrator(timer15);
        }
        long measurement20 = getMeasurement(stats, 10045);
        if (measurement20 != 0) {
            newBuilder.setOtherUserActivityCount(measurement20);
        }
        long measurement21 = getMeasurement(stats, 10046);
        if (measurement21 != 0) {
            newBuilder.setButtonUserActivityCount(measurement21);
        }
        long measurement22 = getMeasurement(stats, 10047);
        if (measurement22 != 0) {
            newBuilder.setTouchUserActivityCount(measurement22);
        }
        long measurement23 = getMeasurement(stats, 10048);
        if (measurement23 != 0) {
            newBuilder.setMobileRxBytes(measurement23);
        }
        long measurement24 = getMeasurement(stats, 10049);
        if (measurement24 != 0) {
            newBuilder.setMobileTxBytes(measurement24);
        }
        long measurement25 = getMeasurement(stats, 10050);
        if (measurement25 != 0) {
            newBuilder.setWifiRxBytes(measurement25);
        }
        long measurement26 = getMeasurement(stats, 10051);
        if (measurement26 != 0) {
            newBuilder.setWifiTxBytes(measurement26);
        }
        long measurement27 = getMeasurement(stats, 10052);
        if (measurement27 != 0) {
            newBuilder.setBluetoothRxBytes(measurement27);
        }
        long measurement28 = getMeasurement(stats, 10053);
        if (measurement28 != 0) {
            newBuilder.setBluetoothTxBytes(measurement28);
        }
        long measurement29 = getMeasurement(stats, 10054);
        if (measurement29 != 0) {
            newBuilder.setMobileRxPackets(measurement29);
        }
        long measurement30 = getMeasurement(stats, 10055);
        if (measurement30 != 0) {
            newBuilder.setMobileTxPackets(measurement30);
        }
        long measurement31 = getMeasurement(stats, 10056);
        if (measurement31 != 0) {
            newBuilder.setWifiRxPackets(measurement31);
        }
        long measurement32 = getMeasurement(stats, 10057);
        if (measurement32 != 0) {
            newBuilder.setWifiTxPackets(measurement32);
        }
        long measurement33 = getMeasurement(stats, 10058);
        if (measurement33 != 0) {
            newBuilder.setBluetoothRxPackets(measurement33);
        }
        long measurement34 = getMeasurement(stats, 10059);
        if (measurement34 != 0) {
            newBuilder.setBluetoothTxPackets(measurement34);
        }
        BatteryMetric.Timer timer16 = getTimer(stats, 10061);
        if (timer16 != null) {
            newBuilder.setMobileRadioActive(timer16);
        }
        long measurement35 = getMeasurement(stats, 10062);
        if (measurement35 != 0) {
            newBuilder.setUserCpuTimeMs(measurement35);
        }
        long measurement36 = getMeasurement(stats, 10063);
        if (measurement36 != 0) {
            newBuilder.setSystemCpuTimeMs(measurement36);
        }
        long measurement37 = getMeasurement(stats, 10064);
        if (measurement37 != 0) {
            newBuilder.setCpuPowerMams(measurement37);
        }
        return newBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void hashNames(BatteryMetric.UidHealthProto.Builder proto, HashingNameSanitizer hashingNameSanitizer) {
        proto.getWakelocksFullList();
        for (int i = 0; i < proto.getWakelocksFullCount(); i++) {
            proto.setWakelocksFull(i, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksFull(i)));
        }
        proto.getWakelocksPartialList();
        for (int i2 = 0; i2 < proto.getWakelocksPartialCount(); i2++) {
            proto.setWakelocksPartial(i2, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksPartial(i2)));
        }
        proto.getWakelocksWindowList();
        for (int i3 = 0; i3 < proto.getWakelocksWindowCount(); i3++) {
            proto.setWakelocksWindow(i3, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksWindow(i3)));
        }
        proto.getWakelocksDrawList();
        for (int i4 = 0; i4 < proto.getWakelocksDrawCount(); i4++) {
            proto.setWakelocksDraw(i4, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksDraw(i4)));
        }
        proto.getSyncsList();
        for (int i5 = 0; i5 < proto.getSyncsCount(); i5++) {
            proto.setSyncs(i5, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.SYNC, proto.getSyncs(i5)));
        }
        proto.getJobsList();
        for (int i6 = 0; i6 < proto.getJobsCount(); i6++) {
            proto.setJobs(i6, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.JOB, proto.getJobs(i6)));
        }
        proto.getSensorsList();
        for (int i7 = 0; i7 < proto.getSensorsCount(); i7++) {
            proto.setSensors(i7, hashingNameSanitizer.hashRawTimerName(HashingNameSanitizer.NameType.SENSOR, proto.getSensors(i7)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sanitizeHashedNames(BatteryMetric.UidHealthProto.Builder proto, HashingNameSanitizer hashingNameSanitizer) {
        proto.getWakelocksFullList();
        for (int i = 0; i < proto.getWakelocksFullCount(); i++) {
            proto.setWakelocksFull(i, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksFull(i)));
        }
        proto.getWakelocksPartialList();
        for (int i2 = 0; i2 < proto.getWakelocksPartialCount(); i2++) {
            proto.setWakelocksPartial(i2, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksPartial(i2)));
        }
        proto.getWakelocksWindowList();
        for (int i3 = 0; i3 < proto.getWakelocksWindowCount(); i3++) {
            proto.setWakelocksWindow(i3, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksWindow(i3)));
        }
        proto.getWakelocksDrawList();
        for (int i4 = 0; i4 < proto.getWakelocksDrawCount(); i4++) {
            proto.setWakelocksDraw(i4, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.WAKELOCK, proto.getWakelocksDraw(i4)));
        }
        proto.getSyncsList();
        for (int i5 = 0; i5 < proto.getSyncsCount(); i5++) {
            proto.setSyncs(i5, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.SYNC, proto.getSyncs(i5)));
        }
        proto.getJobsList();
        for (int i6 = 0; i6 < proto.getJobsCount(); i6++) {
            proto.setJobs(i6, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.JOB, proto.getJobs(i6)));
        }
        proto.getSensorsList();
        for (int i7 = 0; i7 < proto.getSensorsCount(); i7++) {
            proto.setSensors(i7, hashingNameSanitizer.sanitizeHashedTimerName(HashingNameSanitizer.NameType.SENSOR, proto.getSensors(i7)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BatteryMetric.UidHealthProto subtract(BatteryMetric.UidHealthProto a2, BatteryMetric.UidHealthProto b) {
        if (a2 == null || b == null) {
            return a2;
        }
        BatteryMetric.UidHealthProto.Builder newBuilder = BatteryMetric.UidHealthProto.newBuilder();
        if (a2.hasRealtimeBatteryMs()) {
            long realtimeBatteryMs = a2.getRealtimeBatteryMs() - b.getRealtimeBatteryMs();
            if (realtimeBatteryMs != 0) {
                newBuilder.setRealtimeBatteryMs(realtimeBatteryMs);
            }
        }
        if (a2.hasUptimeBatteryMs()) {
            long uptimeBatteryMs = a2.getUptimeBatteryMs() - b.getUptimeBatteryMs();
            if (uptimeBatteryMs != 0) {
                newBuilder.setUptimeBatteryMs(uptimeBatteryMs);
            }
        }
        if (a2.hasRealtimeScreenOffBatteryMs()) {
            long realtimeScreenOffBatteryMs = a2.getRealtimeScreenOffBatteryMs() - b.getRealtimeScreenOffBatteryMs();
            if (realtimeScreenOffBatteryMs != 0) {
                newBuilder.setRealtimeScreenOffBatteryMs(realtimeScreenOffBatteryMs);
            }
        }
        if (a2.hasUptimeScreenOffBatteryMs()) {
            long uptimeScreenOffBatteryMs = a2.getUptimeScreenOffBatteryMs() - b.getUptimeScreenOffBatteryMs();
            if (uptimeScreenOffBatteryMs != 0) {
                newBuilder.setUptimeScreenOffBatteryMs(uptimeScreenOffBatteryMs);
            }
        }
        newBuilder.addAllWakelocksFull(TimerOps.INSTANCE.subtract(a2.getWakelocksFullList(), b.getWakelocksFullList()));
        newBuilder.addAllWakelocksPartial(TimerOps.INSTANCE.subtract(a2.getWakelocksPartialList(), b.getWakelocksPartialList()));
        newBuilder.addAllWakelocksWindow(TimerOps.INSTANCE.subtract(a2.getWakelocksWindowList(), b.getWakelocksWindowList()));
        newBuilder.addAllWakelocksDraw(TimerOps.INSTANCE.subtract(a2.getWakelocksDrawList(), b.getWakelocksDrawList()));
        newBuilder.addAllSyncs(TimerOps.INSTANCE.subtract(a2.getSyncsList(), b.getSyncsList()));
        newBuilder.addAllJobs(TimerOps.INSTANCE.subtract(a2.getJobsList(), b.getJobsList()));
        BatteryMetric.Timer subtract = subtract(a2.hasGpsSensor() ? a2.getGpsSensor() : null, b.hasGpsSensor() ? b.getGpsSensor() : null);
        if (subtract != null) {
            newBuilder.setGpsSensor(subtract);
        }
        newBuilder.addAllSensors(TimerOps.INSTANCE.subtract(a2.getSensorsList(), b.getSensorsList()));
        newBuilder.addAllStatsProcesses(ProcessHealthProtoOps.INSTANCE.subtract(a2.getStatsProcessesList(), b.getStatsProcessesList()));
        newBuilder.addAllStatsPackages(PackageHealthProtoOps.INSTANCE.subtract(a2.getStatsPackagesList(), b.getStatsPackagesList()));
        if (a2.hasWifiIdleMs()) {
            long wifiIdleMs = a2.getWifiIdleMs() - b.getWifiIdleMs();
            if (wifiIdleMs != 0) {
                newBuilder.setWifiIdleMs(wifiIdleMs);
            }
        }
        if (a2.hasWifiRxMs()) {
            long wifiRxMs = a2.getWifiRxMs() - b.getWifiRxMs();
            if (wifiRxMs != 0) {
                newBuilder.setWifiRxMs(wifiRxMs);
            }
        }
        if (a2.hasWifiTxMs()) {
            long wifiTxMs = a2.getWifiTxMs() - b.getWifiTxMs();
            if (wifiTxMs != 0) {
                newBuilder.setWifiTxMs(wifiTxMs);
            }
        }
        if (a2.hasWifiPowerMams()) {
            long wifiPowerMams = a2.getWifiPowerMams() - b.getWifiPowerMams();
            if (wifiPowerMams != 0) {
                newBuilder.setWifiPowerMams(wifiPowerMams);
            }
        }
        if (a2.hasBluetoothIdleMs()) {
            long bluetoothIdleMs = a2.getBluetoothIdleMs() - b.getBluetoothIdleMs();
            if (bluetoothIdleMs != 0) {
                newBuilder.setBluetoothIdleMs(bluetoothIdleMs);
            }
        }
        if (a2.hasBluetoothRxMs()) {
            long bluetoothRxMs = a2.getBluetoothRxMs() - b.getBluetoothRxMs();
            if (bluetoothRxMs != 0) {
                newBuilder.setBluetoothRxMs(bluetoothRxMs);
            }
        }
        if (a2.hasBluetoothTxMs()) {
            long bluetoothTxMs = a2.getBluetoothTxMs() - b.getBluetoothTxMs();
            if (bluetoothTxMs != 0) {
                newBuilder.setBluetoothTxMs(bluetoothTxMs);
            }
        }
        if (a2.hasBluetoothPowerMams()) {
            long bluetoothPowerMams = a2.getBluetoothPowerMams() - b.getBluetoothPowerMams();
            if (bluetoothPowerMams != 0) {
                newBuilder.setBluetoothPowerMams(bluetoothPowerMams);
            }
        }
        if (a2.hasMobileIdleMs()) {
            long mobileIdleMs = a2.getMobileIdleMs() - b.getMobileIdleMs();
            if (mobileIdleMs != 0) {
                newBuilder.setMobileIdleMs(mobileIdleMs);
            }
        }
        if (a2.hasMobileRxMs()) {
            long mobileRxMs = a2.getMobileRxMs() - b.getMobileRxMs();
            if (mobileRxMs != 0) {
                newBuilder.setMobileRxMs(mobileRxMs);
            }
        }
        if (a2.hasMobileTxMs()) {
            long mobileTxMs = a2.getMobileTxMs() - b.getMobileTxMs();
            if (mobileTxMs != 0) {
                newBuilder.setMobileTxMs(mobileTxMs);
            }
        }
        if (a2.hasMobilePowerMams()) {
            long mobilePowerMams = a2.getMobilePowerMams() - b.getMobilePowerMams();
            if (mobilePowerMams != 0) {
                newBuilder.setMobilePowerMams(mobilePowerMams);
            }
        }
        if (a2.hasWifiRunningMs()) {
            long wifiRunningMs = a2.getWifiRunningMs() - b.getWifiRunningMs();
            if (wifiRunningMs != 0) {
                newBuilder.setWifiRunningMs(wifiRunningMs);
            }
        }
        if (a2.hasWifiFullLockMs()) {
            long wifiFullLockMs = a2.getWifiFullLockMs() - b.getWifiFullLockMs();
            if (wifiFullLockMs != 0) {
                newBuilder.setWifiFullLockMs(wifiFullLockMs);
            }
        }
        BatteryMetric.Timer subtract2 = subtract(a2.hasWifiScan() ? a2.getWifiScan() : null, b.hasWifiScan() ? b.getWifiScan() : null);
        if (subtract2 != null) {
            newBuilder.setWifiScan(subtract2);
        }
        if (a2.hasWifiMulticastMs()) {
            long wifiMulticastMs = a2.getWifiMulticastMs() - b.getWifiMulticastMs();
            if (wifiMulticastMs != 0) {
                newBuilder.setWifiMulticastMs(wifiMulticastMs);
            }
        }
        BatteryMetric.Timer subtract3 = subtract(a2.hasAudio() ? a2.getAudio() : null, b.hasAudio() ? b.getAudio() : null);
        if (subtract3 != null) {
            newBuilder.setAudio(subtract3);
        }
        BatteryMetric.Timer subtract4 = subtract(a2.hasVideo() ? a2.getVideo() : null, b.hasVideo() ? b.getVideo() : null);
        if (subtract4 != null) {
            newBuilder.setVideo(subtract4);
        }
        BatteryMetric.Timer subtract5 = subtract(a2.hasFlashlight() ? a2.getFlashlight() : null, b.hasFlashlight() ? b.getFlashlight() : null);
        if (subtract5 != null) {
            newBuilder.setFlashlight(subtract5);
        }
        BatteryMetric.Timer subtract6 = subtract(a2.hasCamera() ? a2.getCamera() : null, b.hasCamera() ? b.getCamera() : null);
        if (subtract6 != null) {
            newBuilder.setCamera(subtract6);
        }
        BatteryMetric.Timer subtract7 = subtract(a2.hasForegroundActivity() ? a2.getForegroundActivity() : null, b.hasForegroundActivity() ? b.getForegroundActivity() : null);
        if (subtract7 != null) {
            newBuilder.setForegroundActivity(subtract7);
        }
        BatteryMetric.Timer subtract8 = subtract(a2.hasBluetoothScan() ? a2.getBluetoothScan() : null, b.hasBluetoothScan() ? b.getBluetoothScan() : null);
        if (subtract8 != null) {
            newBuilder.setBluetoothScan(subtract8);
        }
        BatteryMetric.Timer subtract9 = subtract(a2.hasProcessStateTopMs() ? a2.getProcessStateTopMs() : null, b.hasProcessStateTopMs() ? b.getProcessStateTopMs() : null);
        if (subtract9 != null) {
            newBuilder.setProcessStateTopMs(subtract9);
        }
        BatteryMetric.Timer subtract10 = subtract(a2.hasProcessStateForegroundServiceMs() ? a2.getProcessStateForegroundServiceMs() : null, b.hasProcessStateForegroundServiceMs() ? b.getProcessStateForegroundServiceMs() : null);
        if (subtract10 != null) {
            newBuilder.setProcessStateForegroundServiceMs(subtract10);
        }
        BatteryMetric.Timer subtract11 = subtract(a2.hasProcessStateTopSleepingMs() ? a2.getProcessStateTopSleepingMs() : null, b.hasProcessStateTopSleepingMs() ? b.getProcessStateTopSleepingMs() : null);
        if (subtract11 != null) {
            newBuilder.setProcessStateTopSleepingMs(subtract11);
        }
        BatteryMetric.Timer subtract12 = subtract(a2.hasProcessStateForegroundMs() ? a2.getProcessStateForegroundMs() : null, b.hasProcessStateForegroundMs() ? b.getProcessStateForegroundMs() : null);
        if (subtract12 != null) {
            newBuilder.setProcessStateForegroundMs(subtract12);
        }
        BatteryMetric.Timer subtract13 = subtract(a2.hasProcessStateBackgroundMs() ? a2.getProcessStateBackgroundMs() : null, b.hasProcessStateBackgroundMs() ? b.getProcessStateBackgroundMs() : null);
        if (subtract13 != null) {
            newBuilder.setProcessStateBackgroundMs(subtract13);
        }
        BatteryMetric.Timer subtract14 = subtract(a2.hasProcessStateCachedMs() ? a2.getProcessStateCachedMs() : null, b.hasProcessStateCachedMs() ? b.getProcessStateCachedMs() : null);
        if (subtract14 != null) {
            newBuilder.setProcessStateCachedMs(subtract14);
        }
        BatteryMetric.Timer subtract15 = subtract(a2.hasVibrator() ? a2.getVibrator() : null, b.hasVibrator() ? b.getVibrator() : null);
        if (subtract15 != null) {
            newBuilder.setVibrator(subtract15);
        }
        if (a2.hasOtherUserActivityCount()) {
            long otherUserActivityCount = a2.getOtherUserActivityCount() - b.getOtherUserActivityCount();
            if (otherUserActivityCount != 0) {
                newBuilder.setOtherUserActivityCount(otherUserActivityCount);
            }
        }
        if (a2.hasButtonUserActivityCount()) {
            long buttonUserActivityCount = a2.getButtonUserActivityCount() - b.getButtonUserActivityCount();
            if (buttonUserActivityCount != 0) {
                newBuilder.setButtonUserActivityCount(buttonUserActivityCount);
            }
        }
        if (a2.hasTouchUserActivityCount()) {
            long touchUserActivityCount = a2.getTouchUserActivityCount() - b.getTouchUserActivityCount();
            if (touchUserActivityCount != 0) {
                newBuilder.setTouchUserActivityCount(touchUserActivityCount);
            }
        }
        if (a2.hasMobileRxBytes()) {
            long mobileRxBytes = a2.getMobileRxBytes() - b.getMobileRxBytes();
            if (mobileRxBytes != 0) {
                newBuilder.setMobileRxBytes(mobileRxBytes);
            }
        }
        if (a2.hasMobileTxBytes()) {
            long mobileTxBytes = a2.getMobileTxBytes() - b.getMobileTxBytes();
            if (mobileTxBytes != 0) {
                newBuilder.setMobileTxBytes(mobileTxBytes);
            }
        }
        if (a2.hasWifiRxBytes()) {
            long wifiRxBytes = a2.getWifiRxBytes() - b.getWifiRxBytes();
            if (wifiRxBytes != 0) {
                newBuilder.setWifiRxBytes(wifiRxBytes);
            }
        }
        if (a2.hasWifiTxBytes()) {
            long wifiTxBytes = a2.getWifiTxBytes() - b.getWifiTxBytes();
            if (wifiTxBytes != 0) {
                newBuilder.setWifiTxBytes(wifiTxBytes);
            }
        }
        if (a2.hasBluetoothRxBytes()) {
            long bluetoothRxBytes = a2.getBluetoothRxBytes() - b.getBluetoothRxBytes();
            if (bluetoothRxBytes != 0) {
                newBuilder.setBluetoothRxBytes(bluetoothRxBytes);
            }
        }
        if (a2.hasBluetoothTxBytes()) {
            long bluetoothTxBytes = a2.getBluetoothTxBytes() - b.getBluetoothTxBytes();
            if (bluetoothTxBytes != 0) {
                newBuilder.setBluetoothTxBytes(bluetoothTxBytes);
            }
        }
        if (a2.hasMobileRxPackets()) {
            long mobileRxPackets = a2.getMobileRxPackets() - b.getMobileRxPackets();
            if (mobileRxPackets != 0) {
                newBuilder.setMobileRxPackets(mobileRxPackets);
            }
        }
        if (a2.hasMobileTxPackets()) {
            long mobileTxPackets = a2.getMobileTxPackets() - b.getMobileTxPackets();
            if (mobileTxPackets != 0) {
                newBuilder.setMobileTxPackets(mobileTxPackets);
            }
        }
        if (a2.hasWifiRxPackets()) {
            long wifiRxPackets = a2.getWifiRxPackets() - b.getWifiRxPackets();
            if (wifiRxPackets != 0) {
                newBuilder.setWifiRxPackets(wifiRxPackets);
            }
        }
        if (a2.hasWifiTxPackets()) {
            long wifiTxPackets = a2.getWifiTxPackets() - b.getWifiTxPackets();
            if (wifiTxPackets != 0) {
                newBuilder.setWifiTxPackets(wifiTxPackets);
            }
        }
        if (a2.hasBluetoothRxPackets()) {
            long bluetoothRxPackets = a2.getBluetoothRxPackets() - b.getBluetoothRxPackets();
            if (bluetoothRxPackets != 0) {
                newBuilder.setBluetoothRxPackets(bluetoothRxPackets);
            }
        }
        if (a2.hasBluetoothTxPackets()) {
            long bluetoothTxPackets = a2.getBluetoothTxPackets() - b.getBluetoothTxPackets();
            if (bluetoothTxPackets != 0) {
                newBuilder.setBluetoothTxPackets(bluetoothTxPackets);
            }
        }
        BatteryMetric.Timer subtract16 = subtract(a2.hasMobileRadioActive() ? a2.getMobileRadioActive() : null, b.hasMobileRadioActive() ? b.getMobileRadioActive() : null);
        if (subtract16 != null) {
            newBuilder.setMobileRadioActive(subtract16);
        }
        if (a2.hasUserCpuTimeMs()) {
            long userCpuTimeMs = a2.getUserCpuTimeMs() - b.getUserCpuTimeMs();
            if (userCpuTimeMs != 0) {
                newBuilder.setUserCpuTimeMs(userCpuTimeMs);
            }
        }
        if (a2.hasSystemCpuTimeMs()) {
            long systemCpuTimeMs = a2.getSystemCpuTimeMs() - b.getSystemCpuTimeMs();
            if (systemCpuTimeMs != 0) {
                newBuilder.setSystemCpuTimeMs(systemCpuTimeMs);
            }
        }
        if (a2.hasCpuPowerMams()) {
            long cpuPowerMams = a2.getCpuPowerMams() - b.getCpuPowerMams();
            if (cpuPowerMams != 0) {
                newBuilder.setCpuPowerMams(cpuPowerMams);
            }
        }
        BatteryMetric.UidHealthProto build = newBuilder.build();
        if (isZero(build)) {
            return null;
        }
        return build;
    }

    static boolean isZero(BatteryMetric.UidHealthProto proto) {
        return proto == null || (proto.getRealtimeBatteryMs() <= 0 && proto.getUptimeBatteryMs() <= 0 && proto.getRealtimeScreenOffBatteryMs() <= 0 && proto.getUptimeScreenOffBatteryMs() <= 0 && proto.getWakelocksFullCount() == 0 && proto.getWakelocksPartialCount() == 0 && proto.getWakelocksWindowCount() == 0 && proto.getWakelocksDrawCount() == 0 && proto.getSyncsCount() == 0 && proto.getJobsCount() == 0 && proto.getSensorsCount() == 0 && proto.getStatsPidsCount() == 0 && proto.getStatsProcessesCount() == 0 && proto.getStatsPackagesCount() == 0 && proto.getWifiIdleMs() <= 0 && proto.getWifiRxMs() <= 0 && proto.getWifiTxMs() <= 0 && proto.getWifiPowerMams() <= 0 && proto.getBluetoothIdleMs() <= 0 && proto.getBluetoothRxMs() <= 0 && proto.getBluetoothTxMs() <= 0 && proto.getBluetoothPowerMams() <= 0 && proto.getMobileIdleMs() <= 0 && proto.getMobileRxMs() <= 0 && proto.getMobileTxMs() <= 0 && proto.getMobilePowerMams() <= 0 && proto.getWifiRunningMs() <= 0 && proto.getWifiFullLockMs() <= 0 && proto.getWifiMulticastMs() <= 0 && proto.getOtherUserActivityCount() <= 0 && proto.getButtonUserActivityCount() <= 0 && proto.getTouchUserActivityCount() <= 0 && proto.getMobileRxBytes() <= 0 && proto.getMobileTxBytes() <= 0 && proto.getWifiRxBytes() <= 0 && proto.getWifiTxBytes() <= 0 && proto.getBluetoothRxBytes() <= 0 && proto.getBluetoothTxBytes() <= 0 && proto.getMobileRxPackets() <= 0 && proto.getMobileTxPackets() <= 0 && proto.getWifiRxPackets() <= 0 && proto.getWifiTxPackets() <= 0 && proto.getBluetoothRxPackets() <= 0 && proto.getBluetoothTxPackets() <= 0 && proto.getUserCpuTimeMs() <= 0 && proto.getSystemCpuTimeMs() <= 0 && proto.getCpuPowerMams() <= 0);
    }

    private static long getMeasurement(HealthStats stats, int key) {
        if (stats == null || !stats.hasMeasurement(key)) {
            return 0L;
        }
        return stats.getMeasurement(key);
    }

    private static BatteryMetric.Timer getTimer(HealthStats stats, int key) {
        if (stats == null || !stats.hasTimer(key)) {
            return null;
        }
        return timer(null, stats.getTimer(key));
    }

    private static List<BatteryMetric.Timer> getTimers(HealthStats stats, int key) {
        if (stats != null && stats.hasTimers(key)) {
            return TimerOps.INSTANCE.convert(stats.getTimers(key));
        }
        return Collections.emptyList();
    }

    private static Map<String, Long> getMeasurementsMap(HealthStats stats, int key) {
        return (stats == null || !stats.hasMeasurements(key)) ? Collections.emptyMap() : stats.getMeasurements(key);
    }

    private static Map<String, HealthStats> getStatsMap(HealthStats stats, int key) {
        return (stats == null || !stats.hasStats(key)) ? Collections.emptyMap() : stats.getStats(key);
    }
}
