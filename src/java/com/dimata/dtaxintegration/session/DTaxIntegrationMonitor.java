package com.dimata.dtaxintegration.session;

import com.dimata.dtaxintegration.entity.bi.PajakTypeDetail;
import com.dimata.dtaxintegration.entity.bi.PstPajakTypeDetail;
import com.dimata.dtaxintegration.entity.bi.SearchDataPajak;
import com.dimata.dtaxintegration.entity.inquery.Bphtb;
import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.inquery.Pbb;
import com.dimata.dtaxintegration.entity.inquery.PbbIprotax;
import com.dimata.dtaxintegration.entity.inquery.PstPbbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Retribusi;
import com.dimata.dtaxintegration.entity.inquery.Simpatda;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.dtaxintegration.entity.loghistory.LogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PaymentPbbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PaymentRetribusi;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbbHistory;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentRetribusi;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.dtaxintegration.entity.tagihan.TagihanInsert;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPaymentDetail;
import com.dimata.webclient.EchoLaporanPaymentDetailSetelahNoBukti;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.webclient.EchoTagihanInsert;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

public class DTaxIntegrationMonitor implements Runnable {

    private boolean updateFinish = false;
    private long sleepTimeMinute = 3600L;
    public static String massage = "";
    private static String logErorPosting = "";

    public static String getLogErorPosting() {
        return logErorPosting;
    }

    public static void setLogErorPosting(String aLogErorPosting) {
        logErorPosting = aLogErorPosting;
    }

    public void run() {
        System.out.println("start .... ");

        while (DTaxIntegrationManager.running) {
            try {
                Date newDay = new Date();
                String startDate = Formater.formatDate(newDay, "yyyy-MM-dd");
                switch (AppSetting.TYPE_APP_BACKOFFICE) {
                    case 3:
//                        this.inputPaymentPHRforOpenPHR(startDate, "");
                        break;
                    case 4:
//                        this.inputPaymentPHRforPhrH(startDate, "");
                        break;
                    default:
//                        this.inputPaymentPHR(startDate, "");
                }

                Thread.sleep(120000L);
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
            }
        }

        System.out.println("stop .... ");
    }

    public void prosesSimpatda(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";
        String jumlah = "";
        String idkey = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        tahun = value;
                    }

                    if (count == 3) {
                        bulan = value;
                    }

                    if (count == 4) {
                        idkey = value;
                    }

                    if (count == 5) {
                        String whereSent = " WHERE ID='" + idTagihan + "' AND MASA_PAJAK='" + bulan + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + value + "' AND ID_KEY='" + idkey + "'";
                        this.sentSimpatda(whereSent);
                        count = 0;
                    }
                }
            }
        }

    }

    public synchronized void prosesSimpatdaOpenPhr(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";
        String jumlah = "";
        String idkey = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        ;
                    }

                    if (count == 3) {
                        ;
                    }

                    if (count == 4) {
                        ;
                    }

                    if (count == 5) {
                        String whereSent = " WHERE sNoId='" + idTagihan + "'";
                        this.sentSimpatdaOpenPhr(whereSent);
                        count = 0;
                    }
                }
            }
        }

    }

    public synchronized void prosesSimpatdaPhrH(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";
        String jumlah = "";
        String idkey = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        ;
                    }

                    if (count == 3) {
                        ;
                    }

                    if (count == 4) {
                        ;
                    }

                    if (count == 5) {
                        String whereSent = " WHERE kode_id='" + idTagihan + "'";
                        this.sentSimpatdaPhrH(whereSent);
                        count = 0;
                    }
                }
            }
        }

    }

    public void sentSimpatda(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListSimpatda(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                        tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                        tagihanInsert.setSNoId("" + simpatda.getId());
                        tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                        tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                        tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                        tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                        tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                        tagihanInsert.setSKet_4("" + simpatda.getPokok());
                        tagihanInsert.setSKet_5("" + simpatda.getDenda());
                        tagihanInsert.setSKet_6("" + simpatda.getNoSspdSimpatda());
                        tagihanInsert.setSKet_7("" + simpatda.getKeterangan());
                        tagihanInsert.setSKet_8("");
                        tagihanInsert.setSKet_9("");
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(simpatda.getId());
                                logHistory.setNama(simpatda.getNamaSimpatda());
                                if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(simpatda.getTahunSimpatda());
                                logHistory.setBulan(simpatda.getBulanSimpatda());
                                logHistory.setInstansi(simpatda.getInstansi());
                                if (!simpatda.getDenda().equals("")) {
                                    logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                if (!simpatda.getPokok().equals("")) {
                                    logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                } else {
                                    logHistory.setPokok((double) 0.0F);
                                }

                                logHistory.setAlamat(simpatda.getAlamat());
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void sentSimpatdaOpenPhr(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListSimpatdaOpenPhr(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                        tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                        tagihanInsert.setSNoId("" + simpatda.getId());
                        tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                        tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                        tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                        tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                        tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                        tagihanInsert.setSKet_4("" + simpatda.getPokok());
                        tagihanInsert.setSKet_5("" + simpatda.getDenda());
                        tagihanInsert.setSKet_6("" + simpatda.getKeterangan());
                        tagihanInsert.setSKet_7("" + simpatda.getNpwpd());
                        tagihanInsert.setSKet_8("" + simpatda.getTanggalAwal());
                        tagihanInsert.setSKet_9("" + simpatda.getTanggalAkhir());
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(simpatda.getId());
                                logHistory.setNama(simpatda.getNamaSimpatda());
                                if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(simpatda.getTahunSimpatda());
                                logHistory.setBulan(simpatda.getBulanSimpatda());
                                logHistory.setInstansi(simpatda.getInstansi());
                                if (!simpatda.getDenda().equals("")) {
                                    logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                if (!simpatda.getPokok().equals("")) {
                                    logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                } else {
                                    logHistory.setPokok((double) 0.0F);
                                }

                                logHistory.setAlamat(simpatda.getAlamat());
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public synchronized void sentSimpatdaPhrH(String where) {
        setLogErorPosting("");

        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListSimpatdaPhrH(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                        tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                        tagihanInsert.setSNoId("" + simpatda.getId());
                        tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                        tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                        tagihanInsert.setSKet_1("" + simpatda.getNpwpd());
                        tagihanInsert.setSKet_2("" + simpatda.getJenisUsaha());
                        tagihanInsert.setSKet_3("" + simpatda.getAlamat());
                        tagihanInsert.setSKet_4("" + simpatda.getBulanSimpatda());
                        tagihanInsert.setSKet_5("" + simpatda.getTahunSimpatda());
                        tagihanInsert.setSKet_6("" + simpatda.getJatuhTempo());
                        tagihanInsert.setSKet_7("" + simpatda.getPokok());
                        tagihanInsert.setSKet_8("" + simpatda.getTagihanAdmin());
                        tagihanInsert.setSKet_9("" + simpatda.getDenda());
                        tagihanInsert.setSKet_10("" + simpatda.getWaktu());
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                setLogErorPosting(" Posting Data Pajak :  Berhasil");
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(simpatda.getId());
                                logHistory.setNama(simpatda.getNamaSimpatda());
                                if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(simpatda.getTahunSimpatda());
                                logHistory.setBulan(simpatda.getBulanSimpatda());
                                logHistory.setInstansi(simpatda.getInstansi());
                                if (!simpatda.getDenda().equals("")) {
                                    logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                if (!simpatda.getPokok().equals("")) {
                                    logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                } else {
                                    logHistory.setPokok((double) 0.0F);
                                }

                                logHistory.setAlamat(simpatda.getAlamat());
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            } else {
                                setLogErorPosting(" Posting Data Pajak :  Gagal");
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
                setLogErorPosting(" Posting Data Pajak :  Gagal " + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
            setLogErorPosting(" Posting Data Pajak :  Gagal " + e);
        }

    }

    public void sentAutoOpenPhr(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListSimpatdaOpenPhrAuto(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                        tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                        tagihanInsert.setSNoId("" + simpatda.getId());
                        tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                        tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                        tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                        tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                        tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                        tagihanInsert.setSKet_4("" + simpatda.getPokok());
                        tagihanInsert.setSKet_5("" + simpatda.getDenda());
                        tagihanInsert.setSKet_6("" + simpatda.getKeterangan());
                        tagihanInsert.setSKet_7("" + simpatda.getNpwpd());
                        tagihanInsert.setSKet_8("" + simpatda.getTanggalAwal());
                        tagihanInsert.setSKet_9("" + simpatda.getTanggalAkhir());
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(simpatda.getId());
                                logHistory.setNama(simpatda.getNamaSimpatda());
                                if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(simpatda.getTahunSimpatda());
                                logHistory.setBulan(simpatda.getBulanSimpatda());
                                logHistory.setInstansi(simpatda.getInstansi());
                                if (!simpatda.getDenda().equals("")) {
                                    logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                if (!simpatda.getPokok().equals("")) {
                                    logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                } else {
                                    logHistory.setPokok((double) 0.0F);
                                }

                                logHistory.setAlamat(simpatda.getAlamat());
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public synchronized void sentAutoPhrH(String where) {
        if (DTaxIntegrationManager.running) {
            try {
                try {
                    new Vector();
                    Vector vSimpatda = SessSimpatda.getListSimpatdaPhrHAuto(where);
                    EchoTagihanInsert echo = new EchoTagihanInsert();
                    if (vSimpatda.size() > 0) {
                        for (int i = 0; i < vSimpatda.size(); ++i) {
                            Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                            TagihanInsert tagihanInsert = new TagihanInsert();
                            TagihanDelete tagihanDelete = new TagihanDelete();
                            if (!simpatda.getId().equals("")) {
                                EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                                EchoTagihanDeleteById.setLogErorDeteleDataTagihan("");
                                tagihanDelete.setsUser(AppSetting.USERNAME_PHR);
                                tagihanDelete.setsPassword(AppSetting.PWD_PHR);
                                tagihanDelete.setsInstansi(AppSetting.INSTANSI_PHR);
                                tagihanDelete.setsNoId(simpatda.getId());
                                tagihanDelete.setsRecordId("");
                                echoTagihanDeleteById.action(tagihanDelete);

                                try {
                                    PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                                } catch (Exception var11) {
                                }
                            }

                            tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                            tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                            tagihanInsert.setSNoId("" + simpatda.getId());
                            tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                            tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                            tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                            tagihanInsert.setSKet_1("" + simpatda.getNpwpd());
                            tagihanInsert.setSKet_2("" + simpatda.getJenisUsaha());
                            tagihanInsert.setSKet_3("" + simpatda.getAlamat());
                            tagihanInsert.setSKet_4("" + simpatda.getBulanSimpatda());
                            tagihanInsert.setSKet_5("" + simpatda.getTahunSimpatda());
                            tagihanInsert.setSKet_6("" + simpatda.getJatuhTempo());
                            tagihanInsert.setSKet_7("" + simpatda.getPokok());
                            tagihanInsert.setSKet_8("" + simpatda.getTagihanAdmin());
                            tagihanInsert.setSKet_9("" + simpatda.getDenda());
                            tagihanInsert.setSKet_10("" + simpatda.getWaktu());
                            tagihanInsert.setSKet_11("");
                            tagihanInsert.setSKet_12("");
                            tagihanInsert.setSKet_13("");
                            String resp_code = "";
                            boolean cekHistory = false;
                            if (!cekHistory) {
                                resp_code = echo.action(tagihanInsert);
                                massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                                if (resp_code.equals("00")) {
                                    LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                    logHistory.setId(simpatda.getId());
                                    logHistory.setNama(simpatda.getNamaSimpatda());
                                    if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                                        logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                    } else {
                                        logHistory.setJumlahPajak((double) 0.0F);
                                    }

                                    logHistory.setTahun(simpatda.getTahunSimpatda());
                                    logHistory.setBulan(simpatda.getBulanSimpatda());
                                    logHistory.setInstansi(simpatda.getInstansi());
                                    if (!simpatda.getDenda().equals("")) {
                                        logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                    } else {
                                        logHistory.setDenda((double) 0.0F);
                                    }

                                    if (!simpatda.getPokok().equals("")) {
                                        logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                    } else {
                                        logHistory.setPokok((double) 0.0F);
                                    }

                                    logHistory.setAlamat(simpatda.getAlamat());
                                    PstLogHistoryTransaksi.insertExc(logHistory);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        }

    }

    public void prosesBrrCicil(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        String whereSent = " WHERE NOP='" + idTagihan + "' AND TAHUN='" + value + "'";
                        if (AppSetting.TYPE_APP_BACKOFFICE == 1) {
                            this.sentPBBIpRotaxCicil(whereSent);
                        } else {
                            this.sentPBB(whereSent);
                        }

                        count = 0;
                    }
                }
            }
        }

    }

    public void prosesBrr(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        String whereSent = " WHERE NOP='" + idTagihan + "' AND TAHUN='" + value + "'";
                        if (AppSetting.TYPE_APP_BACKOFFICE == 1) {
                            this.sentPBBIpRotax(whereSent);
                        } else {
                            this.sentPBB(whereSent);
                        }

                        count = 0;
                    }
                }
            }
        }

    }

    public void sentPBB(String where) {
        try {
            try {
                new Vector();
                Vector vPBB = SessSimpatda.getListPBB(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vPBB.size() > 0) {
                    for (int i = 0; i < vPBB.size(); ++i) {
                        Pbb pbb = (Pbb) vPBB.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PBB);
                        tagihanInsert.setSPassword(AppSetting.PWD_PBB);
                        tagihanInsert.setSNoId("" + pbb.getId());
                        tagihanInsert.setSNama("" + pbb.getNama());
                        tagihanInsert.setJumTagihan(Double.valueOf(pbb.getJumlahTagihan()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);
                        tagihanInsert.setSKet_1("" + pbb.getNpwpd());
                        tagihanInsert.setSKet_2("" + pbb.getAlamat());
                        tagihanInsert.setSKet_3("" + pbb.getLetakObjectPajak());
                        tagihanInsert.setSKet_4("" + pbb.getTahun());
                        tagihanInsert.setSKet_5("" + pbb.getTglJatuhTempo());
                        tagihanInsert.setSKet_6("" + pbb.getLuasBumi());
                        tagihanInsert.setSKet_7("" + pbb.getLuasBangunan());
                        tagihanInsert.setSKet_8("" + pbb.getnJOPBumi());
                        tagihanInsert.setSKet_9("" + pbb.getnJOPBangunan());
                        tagihanInsert.setSKet_10("" + pbb.getnJOPTKP());
                        tagihanInsert.setSKet_11("" + pbb.getDenda());
                        tagihanInsert.setSKet_12("" + pbb.getFormula());
                        if (!pbb.getJumlahTagihan().equals("")) {
                            double total = Double.valueOf(pbb.getJumlahTagihan());
                            long mylong = (long) total;
                            ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                            pbb.setTerbilang(convert.getText());
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        } else {
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        }

                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + pbb.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(pbb.getId());
                                logHistory.setNama(pbb.getNama());
                                if (!pbb.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(pbb.getTahun());
                                logHistory.setBulan("");
                                logHistory.setInstansi(pbb.getInstansi());
                                if (!pbb.getDenda().equals("")) {
                                    logHistory.setDenda(Double.valueOf(pbb.getDenda()));
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                logHistory.setAlamat(pbb.getAlamat());
                                logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());
                                if (!pbb.getLuasBangunan().equals("")) {
                                    logHistory.setLuasBangunan(Double.valueOf(pbb.getLuasBangunan()));
                                } else {
                                    logHistory.setLuasBangunan((double) 0.0F);
                                }

                                if (!pbb.getLuasBumi().equals("")) {
                                    logHistory.setLuasBumi(Double.valueOf(pbb.getLuasBumi()));
                                } else {
                                    logHistory.setLuasBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPBangunan().equals("")) {
                                    logHistory.setnJOPBangunan(Double.valueOf(pbb.getnJOPBangunan()));
                                } else {
                                    logHistory.setnJOPBangunan((double) 0.0F);
                                }

                                if (!pbb.getnJOPBumi().equals("")) {
                                    logHistory.setnJOPBumi(Double.valueOf(pbb.getnJOPBumi()));
                                } else {
                                    logHistory.setnJOPBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPTKP().equals("")) {
                                    logHistory.setnJOPTKP(Double.valueOf(pbb.getnJOPTKP()));
                                } else {
                                    logHistory.setnJOPTKP((double) 0.0F);
                                }

                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void sentPBBIpRotax(String where) {
        try {
            try {
                new Vector();
                Vector vPBB = SessSimpatda.getListPBBIprotax(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vPBB.size() > 0) {
                    for (int i = 0; i < vPBB.size(); ++i) {
                        Pbb pbb = (Pbb) vPBB.get(i);
                        double totPambayaran = Double.valueOf(pbb.getJumlahTagihan());
                        double denda = (double) 0.0F;
                        if (pbb.getTahun().equals("2024") || pbb.getTahun().equals("2025")) {
                            double dendaSaatIni = Double.valueOf(pbb.getDenda());
                            double denda1Persen = (double) Math.round(dendaSaatIni * (double) 0.5F);
                            denda = denda1Persen;
                        } else {
                            denda = Math.ceil(Double.valueOf(pbb.getDenda()));
                        }

                        double ygHarusDibayar = totPambayaran + denda;

                        try {
                            pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
                        } catch (Exception var19) {
                        }

                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PBB);
                        tagihanInsert.setSPassword(AppSetting.PWD_PBB);
                        tagihanInsert.setSNoId("" + pbb.getId());
                        tagihanInsert.setSNama("" + pbb.getNama());
                        tagihanInsert.setJumTagihan(ygHarusDibayar);
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);
                        tagihanInsert.setSKet_1("" + pbb.getNpwpd());
                        tagihanInsert.setSKet_2("" + pbb.getAlamat());
                        tagihanInsert.setSKet_3("" + pbb.getLetakObjectPajak());
                        tagihanInsert.setSKet_4("" + pbb.getTahun());
                        tagihanInsert.setSKet_5("" + pbb.getTglJatuhTempo());
                        tagihanInsert.setSKet_6("" + pbb.getLuasBumi());
                        tagihanInsert.setSKet_7("" + pbb.getLuasBangunan());
                        tagihanInsert.setSKet_8("" + pbb.getnJOPBumi());
                        tagihanInsert.setSKet_9("" + pbb.getnJOPBangunan());
                        tagihanInsert.setSKet_10("" + pbb.getnJOPTKP());

                        try {
                            pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
                        } catch (Exception var18) {
                        }

                        if (pbb.getTahun().equals("2024") || pbb.getTahun().equals("2025")) {
                            tagihanInsert.setSKet_11("" + denda);
                            pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + pbb.getTarifSppt() * (pbb.getNjkpSppt() / (double) 100.0F) + " % + " + denda);
                        } else {
                            tagihanInsert.setSKet_11("" + pbb.getDenda());
                            pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + pbb.getTarifSppt() * (pbb.getNjkpSppt() / (double) 100.0F) + " % + " + pbb.getDenda());
                        }

                        tagihanInsert.setSKet_12("" + pbb.getFormula());
                        if (!pbb.getJumlahTagihan().equals("")) {
                            double total = Double.valueOf(pbb.getJumlahTagihan());
                            long mylong = (long) total;
                            ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                            pbb.setTerbilang(convert.getText() + " rupiah ");
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        } else {
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        }

                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + pbb.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(pbb.getId());
                                logHistory.setNama(pbb.getNama());
                                if (!pbb.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(pbb.getTahun());
                                logHistory.setBulan("");
                                logHistory.setInstansi(pbb.getInstansi());
                                if (!pbb.getDenda().equals("")) {
                                    logHistory.setDenda(denda);
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                logHistory.setAlamat(pbb.getAlamat());
                                logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());
                                if (!pbb.getLuasBangunan().equals("")) {
                                    logHistory.setLuasBangunan(pbb.getDluasBangunan());
                                } else {
                                    logHistory.setLuasBangunan((double) 0.0F);
                                }

                                if (!pbb.getLuasBumi().equals("")) {
                                    logHistory.setLuasBumi(pbb.getDluasBumi());
                                } else {
                                    logHistory.setLuasBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPBangunan().equals("")) {
                                    logHistory.setnJOPBangunan(pbb.getDnJOPBangunan());
                                } else {
                                    logHistory.setnJOPBangunan((double) 0.0F);
                                }

                                if (!pbb.getnJOPBumi().equals("")) {
                                    logHistory.setnJOPBumi(pbb.getDnJOPBumi());
                                } else {
                                    logHistory.setnJOPBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPTKP().equals("")) {
                                    logHistory.setnJOPTKP(pbb.getDnJOPTKP());
                                } else {
                                    logHistory.setnJOPTKP((double) 0.0F);
                                }

                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void sentPBBIpRotaxCicil(String where) {
        try {
            try {
                new Vector();
                Vector vPBB = SessSimpatda.getListPBBIprotax(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vPBB.size() > 0) {
                    for (int i = 0; i < vPBB.size(); ++i) {
                        Pbb pbb = (Pbb) vPBB.get(i);
                        double totPambayaran = Double.valueOf(pbb.getJumlahTagihan());
                        double denda = SessPbbIprotax.PerhitunganDenda(pbb.getId(), pbb.getTahun(), pbb.getTglJatuhTempo(), pbb.getJumlahTagihan(), totPambayaran);
                        double ygHarusDibayar = totPambayaran + denda;

                        try {
                            pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
                        } catch (Exception var19) {
                        }

                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PBB);
                        tagihanInsert.setSPassword(AppSetting.PWD_PBB);
                        tagihanInsert.setSNoId("" + pbb.getId());
                        tagihanInsert.setSNama("" + pbb.getNama());
                        tagihanInsert.setJumTagihan(ygHarusDibayar);
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);
                        tagihanInsert.setSKet_1("" + pbb.getNpwpd());
                        tagihanInsert.setSKet_2("" + pbb.getAlamat());
                        tagihanInsert.setSKet_3("" + pbb.getLetakObjectPajak());
                        tagihanInsert.setSKet_4("" + pbb.getTahun());
                        tagihanInsert.setSKet_5("" + pbb.getTglJatuhTempo());
                        tagihanInsert.setSKet_6("" + pbb.getLuasBumi());
                        tagihanInsert.setSKet_7("" + pbb.getLuasBangunan());
                        tagihanInsert.setSKet_8("" + pbb.getnJOPBumi());
                        tagihanInsert.setSKet_9("" + pbb.getnJOPBangunan());
                        tagihanInsert.setSKet_10("" + pbb.getnJOPTKP());

                        try {
                            pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
                        } catch (Exception var18) {
                        }

                        tagihanInsert.setSKet_11("" + denda);
                        pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + pbb.getTarifSppt() * (pbb.getNjkpSppt() / (double) 100.0F) + " % + " + denda);
                        tagihanInsert.setSKet_12("" + pbb.getFormula());
                        if (!pbb.getJumlahTagihan().equals("")) {
                            double total = Double.valueOf(pbb.getJumlahTagihan());
                            long mylong = (long) total;
                            ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                            pbb.setTerbilang(convert.getText() + " rupiah ");
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        } else {
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        }

                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + pbb.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(pbb.getId());
                                logHistory.setNama(pbb.getNama());
                                if (!pbb.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(pbb.getTahun());
                                logHistory.setBulan("");
                                logHistory.setInstansi(pbb.getInstansi());
                                if (!pbb.getDenda().equals("")) {
                                    logHistory.setDenda(denda);
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                logHistory.setAlamat(pbb.getAlamat());
                                logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());
                                if (!pbb.getLuasBangunan().equals("")) {
                                    logHistory.setLuasBangunan(pbb.getDluasBangunan());
                                } else {
                                    logHistory.setLuasBangunan((double) 0.0F);
                                }

                                if (!pbb.getLuasBumi().equals("")) {
                                    logHistory.setLuasBumi(pbb.getDluasBumi());
                                } else {
                                    logHistory.setLuasBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPBangunan().equals("")) {
                                    logHistory.setnJOPBangunan(pbb.getDnJOPBangunan());
                                } else {
                                    logHistory.setnJOPBangunan((double) 0.0F);
                                }

                                if (!pbb.getnJOPBumi().equals("")) {
                                    logHistory.setnJOPBumi(pbb.getDnJOPBumi());
                                } else {
                                    logHistory.setnJOPBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPTKP().equals("")) {
                                    logHistory.setnJOPTKP(pbb.getDnJOPTKP());
                                } else {
                                    logHistory.setnJOPTKP((double) 0.0F);
                                }

                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void prosesBphtb(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        String whereSent = " WHERE ID='" + idTagihan + "' AND NOP='" + value + "'";
                        this.sentBphtb(whereSent);
                        count = 0;
                    }
                }
            }
        }

    }

    public void prosesBphtbIprotax(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        String whereSent = " WHERE NO_ID='" + idTagihan + "' AND SNOID='" + value + "'";
                        this.sentBphtbIprotax(whereSent);
                        count = 0;
                    }
                }
            }
        }

    }

    public void sentBphtb(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListBphtb(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Bphtb bphtb = (Bphtb) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);
                        tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);
                        tagihanInsert.setSNoId("" + bphtb.getId());
                        tagihanInsert.setSNama("" + bphtb.getNama());
                        tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumlahTagihan()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);
                        tagihanInsert.setSKet_1("" + bphtb.getNop());
                        tagihanInsert.setSKet_2("" + bphtb.getLetakObjectPajak());
                        String valStr = Formater.formatNumber(Double.valueOf(bphtb.getPokok()), "#,###");
                        tagihanInsert.setSKet_3("" + valStr);
                        String denda = "0";
                        if (!bphtb.getDenda().equals("")) {
                            denda = Formater.formatNumber(Double.valueOf(bphtb.getDenda()), "#,###");
                        }

                        tagihanInsert.setSKet_4("" + denda);
                        tagihanInsert.setSKet_5("");
                        tagihanInsert.setSKet_6("");
                        tagihanInsert.setSKet_7("");
                        tagihanInsert.setSKet_8("");
                        tagihanInsert.setSKet_9("");
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + bphtb.getId() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(bphtb.getId());
                                logHistory.setNama(bphtb.getNama());
                                if (!bphtb.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun("");
                                logHistory.setBulan("");
                                logHistory.setInstansi(bphtb.getInstansi());
                                logHistory.setDenda((double) 0.0F);
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void sentBphtbIprotax(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListBphtbIprotax(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        BphtbIprotax bphtb = (BphtbIprotax) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);
                        tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);
                        tagihanInsert.setSNoId("" + bphtb.getNoId());
                        tagihanInsert.setSNama("" + bphtb.getNama());
                        tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumTagihan()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);
                        tagihanInsert.setSKet_1("" + bphtb.getsNoId());
                        tagihanInsert.setSKet_2("" + bphtb.getPpat());
                        if (!bphtb.getJumTagihan().equals("")) {
                            double total = Double.valueOf(bphtb.getJumTagihan());
                            long mylong = (long) total;
                            ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                            bphtb.setTerbilang(convert.getText());
                            tagihanInsert.setSKet_3("" + bphtb.getTerbilang());
                        } else {
                            tagihanInsert.setSKet_3("" + bphtb.getTerbilang());
                        }

                        tagihanInsert.setSKet_4("");
                        tagihanInsert.setSKet_5("");
                        tagihanInsert.setSKet_6("");
                        tagihanInsert.setSKet_7("");
                        tagihanInsert.setSKet_8("");
                        tagihanInsert.setSKet_9("");
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + bphtb.getNoId() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(bphtb.getNoId());
                                logHistory.setNama(bphtb.getNama());
                                if (!bphtb.getJumTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun("");
                                logHistory.setBulan("");
                                logHistory.setInstansi(bphtb.getInstansi());
                                logHistory.setDenda((double) 0.0F);
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void sentAutoBphtb(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListAutoBphtb(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Bphtb bphtb = (Bphtb) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);
                        tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);
                        tagihanInsert.setSNoId("" + bphtb.getId());
                        tagihanInsert.setSNama("" + bphtb.getNama());
                        tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumlahTagihan()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);
                        tagihanInsert.setSKet_1("" + bphtb.getNop());
                        tagihanInsert.setSKet_2("" + bphtb.getLetakObjectPajak());
                        String valStr = Formater.formatNumber(Double.valueOf(bphtb.getPokok()), "#,###");
                        tagihanInsert.setSKet_3("" + valStr);
                        String denda = "0";
                        if (!bphtb.getDenda().equals("")) {
                            denda = Formater.formatNumber(Double.valueOf(bphtb.getDenda()), "#,###");
                        }

                        tagihanInsert.setSKet_4("" + denda);
                        tagihanInsert.setSKet_5("");
                        tagihanInsert.setSKet_6("");
                        tagihanInsert.setSKet_7("");
                        tagihanInsert.setSKet_8("");
                        tagihanInsert.setSKet_9("");
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + bphtb.getId() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(bphtb.getId());
                                logHistory.setTib(Long.parseLong(bphtb.getId()));
                                logHistory.setNama(bphtb.getNama());
                                if (!bphtb.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun("");
                                logHistory.setBulan("");
                                logHistory.setInstansi(bphtb.getInstansi());
                                logHistory.setDenda((double) 0.0F);
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }

    public void sentAutoPhr(String where) {
        try {
            try {
                new Vector();
                Vector vSimpatda = SessSimpatda.getListSimpatdaAuto(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vSimpatda.size() > 0) {
                    for (int i = 0; i < vSimpatda.size(); ++i) {
                        Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                        tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                        tagihanInsert.setSNoId("" + simpatda.getId());
                        tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                        tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                        tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                        tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                        tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                        tagihanInsert.setSKet_4("" + simpatda.getPokok());
                        tagihanInsert.setSKet_5("" + simpatda.getDenda());
                        tagihanInsert.setSKet_6("" + simpatda.getNoSspdSimpatda());
                        tagihanInsert.setSKet_7("" + simpatda.getKeterangan());
                        tagihanInsert.setSKet_8("");
                        tagihanInsert.setSKet_9("");
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            try {
                                resp_code = echo.action(tagihanInsert);
                                massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                                if (resp_code.equals("00")) {
                                    LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                    logHistory.setId(simpatda.getId());
                                    logHistory.setNama(simpatda.getNamaSimpatda());
                                    if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                                        logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                    } else {
                                        logHistory.setJumlahPajak((double) 0.0F);
                                    }

                                    logHistory.setTahun(simpatda.getTahunSimpatda());
                                    logHistory.setBulan(simpatda.getBulanSimpatda());
                                    logHistory.setInstansi(simpatda.getInstansi());

                                    try {
                                        if (!simpatda.getDenda().equals("")) {
                                            logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                        } else {
                                            logHistory.setDenda((double) 0.0F);
                                        }
                                    } catch (Exception var12) {
                                        logHistory.setDenda((double) 0.0F);
                                    }

                                    try {
                                        if (!simpatda.getPokok().equals("")) {
                                            logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                        } else {
                                            logHistory.setPokok((double) 0.0F);
                                        }
                                    } catch (Exception var11) {
                                        logHistory.setPokok((double) 0.0F);
                                    }

                                    logHistory.setAlamat(simpatda.getAlamat());
                                    PstLogHistoryTransaksi.insertExc(logHistory);
                                }
                            } catch (Exception var13) {
                                DTaxManagerAutomaticPhr.running = false;
                                DTaxManagerAutomaticPhr.note = " Service Stop Cek NPWPD : " + tagihanInsert.getSNoId();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
                DTaxManagerAutomaticPhr.running = false;
                DTaxManagerAutomaticPhr.note = " Service Stop Database view Compare";
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
            DTaxManagerAutomaticPhr.running = false;
        }

    }

    public void prosesRetribusi(String var) {
        String[] splits = var.split(",");
        int count = 0;
        String idTagihan = "";
        String tahun = "";
        String bulan = "";

        for (String asset : splits) {
            if (asset != "") {
                String[] split = asset.split(";");

                for (String value : split) {
                    ++count;
                    if (count == 1) {
                        idTagihan = value;
                    }

                    if (count == 2) {
                        String whereSent = " WHERE ID='" + idTagihan + "'";
                        this.sentRetribusi(whereSent);
                        count = 0;
                    }
                }
            }
        }

    }

    public void sentRetribusi(String where) {
        try {
            try {
                new Vector();
                Vector vRetribusi = SessSimpatda.getListRetribusi(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vRetribusi.size() > 0) {
                    for (int i = 0; i < vRetribusi.size(); ++i) {
                        Retribusi retribusi = (Retribusi) vRetribusi.get(i);
                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_RETRIBUSI);
                        tagihanInsert.setSPassword(AppSetting.PWD_RETRIBUSI);
                        tagihanInsert.setSNoId("" + retribusi.getNoRekening());
                        tagihanInsert.setSNama("" + retribusi.getNama());
                        tagihanInsert.setJumTagihan(Double.valueOf(retribusi.getJumlahTagihan()));
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_RETRIBUSI);
                        tagihanInsert.setSKet_1("" + retribusi.getTanggalPenerimaan());
                        tagihanInsert.setSKet_2("");
                        tagihanInsert.setSKet_3("");
                        tagihanInsert.setSKet_4("");
                        tagihanInsert.setSKet_5("");
                        tagihanInsert.setSKet_6("");
                        tagihanInsert.setSKet_7("");
                        tagihanInsert.setSKet_8("");
                        tagihanInsert.setSKet_9("");
                        tagihanInsert.setSKet_10("");
                        tagihanInsert.setSKet_11("");
                        tagihanInsert.setSKet_12("");
                        tagihanInsert.setSKet_13("");
                        String resp_code = "";
                        boolean cekHistory = false;
                        cekHistory = SessSimpatda.checkHistoryRetribusi(retribusi.getNoRekening(), retribusi.getTahun(), retribusi.getBulan(), retribusi.getTanggal());
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + retribusi.getNoRekening() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(retribusi.getNoRekening());
                                logHistory.setNama(retribusi.getNama());
                                if (!retribusi.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(retribusi.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(retribusi.getTahun());
                                logHistory.setBulan(retribusi.getBulan());
                                logHistory.setTanggal(retribusi.getTanggal());
                                logHistory.setInstansi(retribusi.getInstansi());
                                logHistory.setIdKey(retribusi.getIdKey());
                                SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
                                String dateStringTransaksi = "" + retribusi.getTanggalPenerimaan();

                                try {
                                    Date transaksiDate = formatter.parse(dateStringTransaksi);
                                    logHistory.setTanggalRetribusi(transaksiDate);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }

                                logHistory.setDenda((double) 0.0F);
                                PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                System.out.println("Err Sent CDR :" + e2);
            }
        } catch (Exception e2) {
            System.out.println("Err Err Sent CDR :" + e2);
        }

    }

    

   

    

   

    public void inputPaymentPBB(String dateLaporan, String noID) {
        try {
            try {
                new Vector();
                EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                new Date();
                LaporanPayment laporanPayment = new LaporanPayment();
                laporanPayment.setsUser(AppSetting.USERNAME_PBB);
                laporanPayment.setsPassword(AppSetting.PWD_PBB);
                laporanPayment.setsInstansi(AppSetting.INSTANSI_PBB);
                laporanPayment.setsNoId("" + noID);
                laporanPayment.setsDate("" + dateLaporan);
                Vector vPaymentPBB = echoLaporan.getListPaymentDetailPBB(laporanPayment);
                if (vPaymentPBB.size() > 0) {
                    for (int i = 0; i < vPaymentPBB.size(); ++i) {
                        Payment payment = (Payment) vPaymentPBB.get(i);
                        PaymentPbb paymentPbb = new PaymentPbb();
                        paymentPbb.setIdPaymentBank(Long.parseLong(payment.getId()));
                        paymentPbb.setKdPropinsi("");
                        paymentPbb.setKdDati2("");
                        paymentPbb.setKdKecamata("");
                        paymentPbb.setKdKelurahan("");
                        paymentPbb.setKdBlok("");
                        paymentPbb.setNoUrut("");
                        paymentPbb.setKdJnsOp("");
                        paymentPbb.setThnPajakSppt("" + payment.getTahun());
                        paymentPbb.setPembayaranSpptKe((double) 0.0F);
                        paymentPbb.setKdKanwilBank("");
                        paymentPbb.setKdKppbbBank("");
                        paymentPbb.setKdBankTunggal("");
                        paymentPbb.setKdBankPersepsi("");
                        paymentPbb.setKdTp("");
                        if (!payment.getDenda().equals("")) {
                            paymentPbb.setDendaSppt(Double.valueOf(payment.getDenda()));
                        }

                        if (!payment.getTagihan().equals("")) {
                            paymentPbb.setJmlSpptYgDibayar(Double.valueOf(payment.getTagihan()));
                        }

                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        String dateStringTransaksi = "" + payment.getTglTx();

                        try {
                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                            paymentPbb.setTglPembayaranSppt(transaksiDate);
                            paymentPbb.setTglRekamByrSppt(transaksiDate);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        paymentPbb.setNop(Long.valueOf(payment.getNoId()));
                        paymentPbb.setNipRekamByrSppt("090909090");
                        paymentPbb.setStatus(Integer.parseInt(payment.getStsReversal()));

                        try {
                            boolean cekHistory = SessSimpatda.checkPaymentPBB(payment.getId());
                            if (cekHistory) {
                                String idKey = SessSimpatda.checkKeyIdPbb(payment.getNoId(), payment.getTahun(), payment.getBulan(), (double) 0.0F);
                                paymentPbb.setIdKey(idKey);

                                try {
                                    PstPaymentPbbHistory.insertExc(paymentPbb);
                                } catch (Exception var16) {
                                    System.err.println("tidak masuk history payment pbb");
                                }

                                long oid = PstPaymentPbb.insertExc(paymentPbb);
                                if (payment.getStsReversal().equals("1")) {
                                    SessSimpatda.updateStatusRaversalPbb(payment.getNoId(), payment.getTahun(), payment.getBulan(), (double) 0.0F);
                                }
                            }
                        } catch (Exception var17) {
                            System.out.print("Tidak bisa proses input payment");
                        }
                    }
                }
            } catch (Exception e2) {
                System.out.println("Err inputPaymentPBB :" + e2);
            }
        } catch (Exception e2) {
            System.out.println("Err inputPaymentPBB :" + e2);
        }

    }

    public void inputPaymentPBBIproTax(String dateLaporan, String noID) {        
        try {
                    long mulaiInputBaru=0;
                    Date sekarang = new Date();
                    SimpleDateFormat formatJamMenitDetik = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    String waktuSekarang = formatJamMenitDetik.format(sekarang);
                    System.out.println("Waktu dimulai input sinkronisasi = "+waktuSekarang);
                    
                    EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();                    
                    LaporanPayment laporanPayment = new LaporanPayment();
                    laporanPayment.setsUser(AppSetting.USERNAME_PBB);
                    laporanPayment.setsPassword(AppSetting.PWD_PBB);
                    laporanPayment.setsInstansi(AppSetting.INSTANSI_PBB);
                    laporanPayment.setsNoId("" + noID);
                    laporanPayment.setsDate("" + dateLaporan);

                    Vector vPaymentPBB = new Vector();
                    try {
                        vPaymentPBB = echoLaporan.getListPaymentDetailPBB(laporanPayment);                        
                    } catch (Exception e) {
                        System.out.println("[ERROR] getListPaymentDetailPBB gagal - noID: " + noID + ", dateLaporan: " + dateLaporan);
                        e.printStackTrace();
                    }
                    Date dateNow = new Date();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    String dateNowStr = sdf.format(dateNow);
                    String sqlPaymentToday  = "SELECT "+ PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_NOTRANSAKSIBYRSPPTBANK] + " FROM VIEW_PEMBAYARAN_PBB"
                                                + " WHERE " + PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_KDBANKPERSEPSI] + " = 00 "
                                                + " AND " + PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_KDBANKTUNGGAL] + " = 00 "
                                                + " AND " + PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_KDTP] + " = 05 "
                                                + " AND " + PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_KDSUMBERDATA] + " = 0 "
                                                + " AND " + PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_TGLPEMBAYARANSPPT]+" >= TO_DATE ('"+dateLaporan+" 00:00:00','YYYY-MM-DD HH24:MI:SS')"
                                                + " AND " + PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_TGLPEMBAYARANSPPT]+" < TO_DATE ('"+dateLaporan+" 23:59:00','YYYY-MM-DD HH24:MI:SS')";
                    Set<String> preloadPembayaranNow = new HashSet<>();                    
                    
                    DBResultSet dbrs2 = DBHandler.execQueryResult(sqlPaymentToday);
                    
                    ResultSet rs2 = dbrs2.getResultSet();
                    while (rs2.next()){
                        preloadPembayaranNow.add(rs2.getString(PstPaymentPbbIprotax.fieldNames[PstPaymentPbbIprotax.FLD_NOTRANSAKSIBYRSPPTBANK]));  
                    }
                    
                    rs2.close();
                    DBResultSet.close(dbrs2);
                    System.out.println("Besar yang sudah masuk hari ini = "+preloadPembayaranNow.size());
                    System.out.println("Besar data payment hari ini = "+vPaymentPBB.size());
                    if (vPaymentPBB != null && vPaymentPBB.size() > 0) {                        
                        for (int i = 0; i < vPaymentPBB.size(); ++i) {                            
                            Payment payment = (Payment) vPaymentPBB.get(i);
                            PaymentPbbIprotax paymentPbb = new PaymentPbbIprotax();
                            String nop = payment.getNoId();
                            
                            if(preloadPembayaranNow.contains(payment.getId())){                                
                                continue;
                            }
                            mulaiInputBaru = System.currentTimeMillis();                            
                            // 1. Check NOP
                            PbbIprotax pbbIprotax = new PbbIprotax();
                            try {
                                pbbIprotax = PstPbbIprotax.checkNOp(nop, payment.getTahun());
                            } catch (Exception e) {
                                System.out.println("[ERROR] checkNOp gagal - NOP: " + nop + ", Tahun: " + payment.getTahun());
                                e.printStackTrace();
                                continue;
                            }

                            // 2. Set data dari pbbIprotax ke paymentPbb
                            try {
                                paymentPbb.setKdProvinsi(pbbIprotax.getKdProvinsi());
                                paymentPbb.setKdDati2(pbbIprotax.getKdDati2());
                                paymentPbb.setKdKecamatan(pbbIprotax.getKdKecamatan());
                                paymentPbb.setKdKelurahan(pbbIprotax.getKdKelurahan());
                                paymentPbb.setKdBlock(pbbIprotax.getKdBlock());
                                paymentPbb.setNoUrut(pbbIprotax.getNoUrut());
                                paymentPbb.setNoJnsOp(pbbIprotax.getNoJnsOp());
                                paymentPbb.setThnPajakSppt("" + payment.getTahun());
                            } catch (Exception e) {
                                System.out.println("[ERROR] Set data pbbIprotax gagal - NOP: " + nop);
                                e.printStackTrace();
                                continue;
                            }

                            // 3. Get count / noUrut
                            try {
                                int noUrut = PstPaymentPbbIprotax.getCount(" NOP ='" + nop + "' AND THN_PAJAK_SPPT='" + payment.getTahun() + "'");
                                if (noUrut == 0) {
                                    ++noUrut;
                                } else {
                                    ++noUrut;
                                }
                                paymentPbb.setPembayaranSpptKe(noUrut);
                            } catch (Exception e) {
                                System.out.println("[ERROR] getCount gagal - NOP: " + nop + ", Tahun: " + payment.getTahun());
                                e.printStackTrace();
                                continue;
                            }

                            // 4. Set denda & tagihan
                            try {
                                if (!payment.getDenda().equals("")) {
                                    paymentPbb.setJmlDendaSppt(Double.parseDouble(FRMHandler.deFormatStringDecimal(payment.getDenda())));
                                }
                                if (!payment.getTagihan().equals("")) {
                                    paymentPbb.setJmlPbbYgDibayar(Double.valueOf(payment.getTagihan()));
                                }
                            } catch (Exception e) {
                                System.out.println("[ERROR] Set denda/tagihan gagal - NOP: " + nop + ", Denda: " + payment.getDenda() + ", Tagihan: " + payment.getTagihan());
                                e.printStackTrace();
                                continue;
                            }

                            // 5. Set data statis paymentPbb
                            try {
                                paymentPbb.setUraianBayarSppt("");
                                paymentPbb.setKdSumberData("0");
                                paymentPbb.setNoTransaksiByrSppt("" + payment.getKetTagihan());
                                paymentPbb.setNoTransaksiByrSpptKolektif("");
                                paymentPbb.setNoTransaksiByrSpptBank("" + payment.getId());
                                paymentPbb.setKdBankTunggal("00");
                                paymentPbb.setKdBankPersepsi("00");
                                paymentPbb.setKdTp("05");
                                paymentPbb.setUserBankRekam(payment.getKdUser());
                                paymentPbb.setStatus(Integer.parseInt(payment.getStsReversal()));
                                paymentPbb.setStatusRaversal(Integer.parseInt(payment.getStsReversal()));
                                paymentPbb.setNamaPenyetor(payment.getNama());
                            } catch (Exception e) {
                                System.out.println("[ERROR] Set data statis gagal - NOP: " + nop + ", StsReversal: " + payment.getStsReversal() + ", Id: " + payment.getId());
                                e.printStackTrace();
                                continue;
                            }

                            // 6. Parse tanggal transaksi
                            try {
                                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
                                String dateStringTransaksi = "" + payment.getTglTx();
                                Date transaksiDate = formatter.parse(dateStringTransaksi);
                                Date rekamDate = new Date();                                
                                paymentPbb.setTglPembayaranSppt(transaksiDate);
                                paymentPbb.setTglRekamByrSppt(rekamDate);
                                

                            } catch (Exception e) {
                                System.out.println("[ERROR] Parse tanggal gagal - NOP: " + nop + ", TglTx: " + payment.getTglTx());
                                e.printStackTrace();
                                SimpleDateFormat formatDateOnly = new SimpleDateFormat("yyyy-MM-dd");
                                Date transaksiDateOnly = formatDateOnly.parse(dateLaporan);
                                paymentPbb.setTglPembayaranSppt(transaksiDateOnly);
                                paymentPbb.setTglRekamByrSppt(transaksiDateOnly);
                            }

                            // 7. Proses insert / update / reversal
                            try {
                                boolean cekHistory = PstPaymentPbbIprotax.checkPaymentPBBIprotax(payment.getId());

                                if (payment.getStsReversal().equals("1")) {
                                    if (paymentPbb.getJmlPbbYgDibayar() > (double) 0.0F) {
                                        try {
                                            boolean cekRaversalData = SessPbbIprotax.checkPaymentPBBRaversalIprotax(payment.getId());

                                            if (cekRaversalData) {
                                                try {
                                                    int oid = SessPbbIprotax.DeleteDataPembayaran(payment.getId(),
                                                            paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(),
                                                            paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(),
                                                            paymentPbb.getKdBlock(), paymentPbb.getNoUrut(),
                                                            paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "0");
                                                    if (oid != 0) {
                                                        try {
                                                            long var10000 = (long) SessPbbIprotax.UpdateDataTagihan(
                                                                    paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(),
                                                                    paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(),
                                                                    paymentPbb.getKdBlock(), paymentPbb.getNoUrut(),
                                                                    paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "0");
                                                        } catch (Exception e) {
                                                            System.out.println("[ERROR] UpdateDataTagihan (reversal) gagal - NOP: " + nop + ", Id: " + payment.getId());
                                                            e.printStackTrace();
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    System.out.println("[ERROR] DeleteDataPembayaran gagal - NOP: " + nop + ", Id: " + payment.getId());
                                                    e.printStackTrace();
                                                }
                                            } else {
                                                try {
                                                    SessPbbIprotax.insertPaymentPbbRaversalIprotax(paymentPbb);
                                                } catch (Exception e) {
                                                    System.out.println("[ERROR] insertPaymentPbbRaversalIprotax gagal - NOP: " + nop + ", Id: " + payment.getId());
                                                    e.printStackTrace();
                                                }
                                            }
                                        } catch (Exception e) {
                                            System.out.println("[ERROR] checkPaymentPBBRaversalIprotax gagal - Id: " + payment.getId());
                                            e.printStackTrace();
                                        }
                                    }
                                } else if (cekHistory) {
                                    try {
                                        long oid2 = PstPaymentPbbIprotax.insertExc(paymentPbb);
                                        if (oid2 != 0L) {
                                            try {
                                                long var27 = (long) SessPbbIprotax.UpdateDataTagihan(
                                                        paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(),
                                                        paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(),
                                                        paymentPbb.getKdBlock(), paymentPbb.getNoUrut(),
                                                        paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "1");
                                            } catch (Exception e) {
                                                System.out.println("[ERROR] UpdateDataTagihan (insert) gagal - NOP: " + nop + ", Id: " + payment.getId());
                                                e.printStackTrace();
                                            }
                                        }
                                    } catch (Exception e) {
                                        System.out.println("[ERROR] insertExc gagal - NOP: " + nop + ", Id: " + payment.getId());
                                        e.printStackTrace();
                                    }
                                }

                            } catch (Exception var20) {
                                System.out.println("[ERROR] Tidak bisa proses input payment - NOP: " + nop + ", Id: " + payment.getId());
                                var20.printStackTrace();
                            }

                        } // end for
                        if(mulaiInputBaru!=0){
                        System.out.println("Waktu untuk input payment baru = "+ (System.currentTimeMillis() - mulaiInputBaru)+" ms");
                        }
                    }
                } catch (Exception e2) {
                    System.out.println("[ERROR] Err inputPaymentPBB outer-try: " + e2.getMessage());
                    e2.printStackTrace();
                }                    
    }

    public void inputPaymentBphtb(String dateLaporan, String noID) {
        try {
            try {
                new Vector();
                EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                new Date();
                LaporanPayment laporanPayment = new LaporanPayment();
                laporanPayment.setsUser(AppSetting.USERNAME_BPHTB);
                laporanPayment.setsPassword(AppSetting.PWD_BPHTB);
                laporanPayment.setsInstansi(AppSetting.INSTANSI_BPHTB);
                laporanPayment.setsNoId("" + noID);
                laporanPayment.setsDate("" + dateLaporan);
                Vector vPaymentBphtb = echoLaporan.getListPaymentDetailBPHTB(laporanPayment);
                if (vPaymentBphtb.size() > 0) {
                    for (int i = 0; i < vPaymentBphtb.size(); ++i) {
                        Payment payment = (Payment) vPaymentBphtb.get(i);
                        PaymentBphtb paymentBphtb = new PaymentBphtb();
                        paymentBphtb.setNoTib(Long.valueOf(payment.getNoId()));
                        paymentBphtb.setIdPaymentBank(Long.valueOf(payment.getId()));
                        if (!payment.getTagihan().equals("")) {
                            paymentBphtb.setJumlahBayar(Double.valueOf(payment.getTagihan()));
                        }

                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        String dateStringTransaksi = "" + payment.getTglTx();

                        try {
                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                            paymentBphtb.setTglBayar(transaksiDate);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));

                        try {
                            boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                            if (cekHistory) {
                                String idKey = SessSimpatda.checkKeyIdBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), (double) 0.0F);
                                paymentBphtb.setIdKey(idKey);
                                long oid = PstPaymentBphtb.insertExc(paymentBphtb);
                                if (payment.getStsReversal().equals("1")) {
                                    SessSimpatda.updateStatusRaversalBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), (double) 0.0F);
                                }
                            }
                        } catch (Exception var16) {
                            System.out.print("Tidak bisa proses input payment");
                        }
                    }
                }
            } catch (Exception e2) {
                System.out.println("inputPaymentBphtb :" + e2);
            }
        } catch (Exception e2) {
            System.out.println("inputPaymentBphtb :" + e2);
        }

    }

    public void inputPaymentBphtbIprotax(String dateLaporan, String noID) {
        try {
            try {
                new Vector();
                EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                new Date();
                LaporanPayment laporanPayment = new LaporanPayment();
                laporanPayment.setsUser(AppSetting.USERNAME_BPHTB);
                laporanPayment.setsPassword(AppSetting.PWD_BPHTB);
                laporanPayment.setsInstansi(AppSetting.INSTANSI_BPHTB);
                laporanPayment.setsNoId("" + noID);
                laporanPayment.setsDate("" + dateLaporan);
                Vector vPaymentBphtb = echoLaporan.getListPaymentDetailIprotax(laporanPayment);
                if (vPaymentBphtb.size() > 0) {
                    for (int i = 0; i < vPaymentBphtb.size(); ++i) {
                        Payment payment = (Payment) vPaymentBphtb.get(i);
                        PaymentBphtbIprotax paymentBphtb = new PaymentBphtbIprotax();
                        String nop = payment.getNoId();
                        BphtbIprotax bphtbIprotax = PstPaymentBphtbIprotax.checkNOp(nop, payment.getTahun());
                        paymentBphtb.setKdProvinsi(bphtbIprotax.getKdPropinsi());
                        paymentBphtb.setKdDati2(bphtbIprotax.getKdDati2());
                        paymentBphtb.setThbBphtb(bphtbIprotax.getThnBphtb());
                        paymentBphtb.setBlnBphtb(bphtbIprotax.getBlnBphtb());
                        paymentBphtb.setTglBphtb(bphtbIprotax.getTglBphtb());
                        paymentBphtb.setNoUrutBphtb(bphtbIprotax.getNoUrutBphtb());
                        paymentBphtb.setIndeksBphtb(bphtbIprotax.getIndeksBphtb());
                        paymentBphtb.setKdPejabat(bphtbIprotax.getKdPejabat());
                        paymentBphtb.setKdBankTunggal("00");
                        paymentBphtb.setKdBankPersepsi("00");
                        paymentBphtb.setTglPembayaranReal(bphtbIprotax.getTglBayar());
                        if (!payment.getTagihan().equals("")) {
                            paymentBphtb.setBphtbSdhBayar(Math.abs(Double.valueOf(payment.getTagihan())));
                        }

                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                        String dateStringTransaksi = "" + payment.getTglTx();

                        try {
                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                            paymentBphtb.setTglPembayaran(transaksiDate);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        paymentBphtb.setNoTransBayar("" + payment.getId());
                        paymentBphtb.setNamaWP(bphtbIprotax.getNama());
                        if (!bphtbIprotax.getJumTagihan().equals("")) {
                            paymentBphtb.setBphtbKurangBayar(Math.abs(Double.valueOf(bphtbIprotax.getJumTagihan()) - paymentBphtb.getBphtbSdhBayar()));
                        }

                        paymentBphtb.setKdKecamatanOp(bphtbIprotax.getKdKecamatanOp());
                        paymentBphtb.setKdKelurahanOp(bphtbIprotax.getKdKelurahanOp());
                        paymentBphtb.setKdBlokOp(bphtbIprotax.getKdBlokOp());
                        paymentBphtb.setNoUrutOp(bphtbIprotax.getNoUrutOp());
                        paymentBphtb.setKdJnsOp(bphtbIprotax.getKdJenisOp());
                        paymentBphtb.setKdTp("05");
                        paymentBphtb.setUserBankRekam(payment.getKdUser());
                        paymentBphtb.setNmPenyetor(payment.getNama());
                        paymentBphtb.setKdSumberData("0");
                        paymentBphtb.setNoTransaksiBayar(payment.getId());
                        paymentBphtb.setNoTransaksiBayarBank(payment.getId());
                        paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));

                        try {
                            boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                            if (cekHistory) {
                                String idKey = SessSimpatda.checkKeyIdBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), (double) 0.0F);
                                if (payment.getStsReversal().equals("1")) {
                                    boolean cekHistoryReversal = SessSimpatda.checkPaymentBphtbReversal(payment.getId());
                                    if (cekHistoryReversal) {
                                        boolean zzz = SessSimpatda.insertPaymentPbbRaversalIprotax(paymentBphtb);
                                        String whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi() + "' AND KD_DATI2 = '" + bphtbIprotax.getKdDati2() + "' AND THN_BPHTB = '" + bphtbIprotax.getThnBphtb() + "'  AND BLN_BPHTB = '" + bphtbIprotax.getBlnBphtb() + "'  AND TGL_BPHTB = '" + bphtbIprotax.getTglBphtb() + "'  AND NO_URUT_BPHTB = '" + bphtbIprotax.getNoUrutBphtb() + "' AND INDEKS_BPHTB = '" + bphtbIprotax.getIndeksBphtb() + "'";
                                        String sql = " UPDATE IPROTAXBPHTB.DAT_SSB_WP SET KD_BANK_TUNGGAL = '00', KD_BANK_PERSEPSI = '00', NO_TRANS_BAYAR = '0', TGL_BAYAR_SSB_WP = NULL WHERE " + whereUpdate;

                                        try {
                                            DBHandler.execUpdate(sql);
                                        } catch (DBException e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                } else {
                                    long oid = PstPaymentBphtbIprotax.insertExc(paymentBphtb);
                                    String whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi() + "' AND KD_DATI2 = '" + bphtbIprotax.getKdDati2() + "' AND THN_BPHTB = '" + bphtbIprotax.getThnBphtb() + "'  AND BLN_BPHTB = '" + bphtbIprotax.getBlnBphtb() + "'  AND TGL_BPHTB = '" + bphtbIprotax.getTglBphtb() + "'  AND NO_URUT_BPHTB = '" + bphtbIprotax.getNoUrutBphtb() + "' AND INDEKS_BPHTB = '" + bphtbIprotax.getIndeksBphtb() + "'";
                                    String sql = " UPDATE IPROTAXBPHTB.DAT_SSB_WP SET KD_BANK_TUNGGAL = '00', KD_BANK_PERSEPSI = '00', NO_TRANS_BAYAR = '" + payment.getId() + "', TGL_BAYAR_SSB_WP = TO_DATE('" + Formater.formatDate(paymentBphtb.getTglPembayaran(), "yyyy-MM-dd") + "','YYYY-MM-DD') WHERE " + whereUpdate;

                                    try {
                                        DBHandler.execUpdate(sql);
                                    } catch (DBException e2) {
                                        e2.printStackTrace();
                                    }

                                    sql = " UPDATE IPROTAXBPHTB.DAT_BPHTB SET NO_TRANS_BAYAR = '" + payment.getId() + "' WHERE " + whereUpdate;

                                    try {
                                        int e2 = DBHandler.execUpdate(sql);
                                    } catch (DBException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        } catch (Exception var24) {
                            System.out.print("Tidak bisa proses input payment");
                        }
                    }
                }
            } catch (Exception e3) {
                System.out.println("inputPaymentBphtb :" + e3);
            }
        } catch (Exception e3) {
            System.out.println("inputPaymentBphtb :" + e3);
        }

    }

    

    public static int getIdleSleepTime(long current, long delay, long quarter, long day, long night) {
        long gap = 0L;
        if (current < delay) {
            System.out.println("_______________ start service monitoy sebelum delay");
            gap = delay - current - 100L;
            return (int) gap;
        } else if (current == delay) {
            System.out.println("_______________ start service monitoy sama delay");
            return 0;
        } else if (current > delay && current < quarter) {
            System.out.println("_______________ start service monitoy sebelum quarter");
            gap = quarter - current - 100L;
            return (int) gap;
        } else if (current == quarter) {
            System.out.println("_______________  start service monitoy sama delay");
            return 0;
        } else if (current > quarter && current < day) {
            System.out.println("_______________  start service monitoy sebelum day");
            gap = day - current - 100L;
            return (int) gap;
        } else if (current == day) {
            System.out.println("_______________  start service monitoy sama day");
            return 0;
        } else if (current > day && current < night) {
            System.out.println("_______________  start service monitoy sebelum night");
            gap = night - current - 100L;
            return (int) gap;
        } else if (current == night) {
            System.out.println("_______________  start service monitoy sama delay");
            return 0;
        } else {
            System.out.println("_______________  start service monitoy sebelum delay besoknya");
            gap = delay - current - 100L;
            return (int) gap;
        }
    }

    public void sentDataBI(String where) {
        try {
            new SearchDataPajak();
            Date dStartDate = new Date();
            String startDate = "";
            String endDate = "";

            try {
                startDate = Formater.formatDate(dStartDate, "yyyy-MM-dd");
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                endDate = Formater.formatDate(dStartDate, "yyyy-MM-dd");
            } catch (Exception e) {
                e.printStackTrace();
            }

            new Vector();
            Vector e = PstPajakTypeDetail.list(0, 0, "", "");
            if (e.size() > 0) {
                for (int i = 0; i < e.size(); ++i) {
                    PajakTypeDetail pajakTypeDetail = (PajakTypeDetail) e.get(i);
                    SearchDataPajak searchDataPajak = new SearchDataPajak();
                    searchDataPajak.setPajakDetailId(pajakTypeDetail.getOID());
                    searchDataPajak.setStartDate(startDate);
                    searchDataPajak.setEndDate(endDate);
                    searchDataPajak.setQueryPajak(pajakTypeDetail.getPajakQuery());
                    searchDataPajak.setColomDate(pajakTypeDetail.getColomDate());
                    int hasilDelete = SessDataPajak.deleteDataPajak(searchDataPajak);
                    Vector vDataPajak = SessDataPajak.getListDataPajak(searchDataPajak);

                    try {
                        SessDataPajak.action(4, searchDataPajak, vDataPajak, pajakTypeDetail);
                    } catch (Exception var12) {
                    }
                }
            }
        } catch (Exception var15) {
        }

    }

    public static String dateConvert(String dateString) {
        String[] arr = dateString.split("-");
        String day = arr[0];
        String month = arr[1];
        String year = arr[2];
        String date = "";
        String realMonth = "";
        switch (month) {
            case "JAN":
                realMonth = "01";
                break;
            case "FEB":
                realMonth = "02";
                break;
            case "MAR":
                realMonth = "03";
                break;
            case "APR":
                realMonth = "04";
                break;
            case "MEI":
                realMonth = "05";
                break;
            case "JUN":
                realMonth = "06";
                break;
            case "JUL":
                realMonth = "07";
                break;
            case "AGT":
                realMonth = "08";
                break;
            case "SEP":
                realMonth = "09";
                break;
            case "OKT":
                realMonth = "10";
                break;
            case "NOV":
                realMonth = "11";
                break;
            case "DES":
                realMonth = "12";
        }

        date = day + "-" + realMonth + "-" + year;
        return date;
    }

    public static int getIdleSleepTime(long current, long delay) {
        long gap = 0L;
        if (current < delay) {
            System.out.println("_______________ start service monitoy sebelum delay");
            gap = delay - current - 100L;
            return (int) gap;
        } else {
            return (int) gap;
        }
    }

    public long getSleepTimeMinute() {
        return this.sleepTimeMinute;
    }

    public void setSleepTimeMinute(long sleepTimeMinute) {
        this.sleepTimeMinute = sleepTimeMinute;
    }

    public void sentPBBIpRotaxV2(String where) {
        try {
            try {
                new Vector();
                Vector<Pbb> vPBB = SessSimpatda.getListPBBIprotaxV2(where);
                EchoTagihanInsert echo = new EchoTagihanInsert();
                if (vPBB.size() > 0) {
                    for (int i = 0; i < vPBB.size(); ++i) {
                        Pbb pbb = (Pbb) vPBB.get(i);
                        double jumlahTagihan = Double.valueOf(pbb.getJumlahTagihan());
                        Date tglJatuhTempo = (new SimpleDateFormat("dd-MM-yyyy")).parse(pbb.getTglJatuhTempo());
                        Calendar startCalendar = Calendar.getInstance();
                        Calendar endCalendar = Calendar.getInstance();
                        startCalendar.setTime(tglJatuhTempo);
                        int tunggakan = 0;
                        int diffYear = 0;
                        int diffMonth = 0;
                        int typePembayaran = 0;
                        String wherePembayaran = "NOP=" + pbb.getId() + " AND THN_PAJAK_SPPT=" + pbb.getTahun();
                        Vector<PaymentPbb> listPembayaran = PstPaymentPbb.listIpprotax(0, 0, wherePembayaran, "PEMBAYARAN_SPPT_KE");
                        double totalPembayaran = (double) 0.0F;
                        double pembayaranPertama = (double) 0.0F;
                        double pembayaranDenda = (double) 0.0F;
                        Date tglDendaSeharusnya = null;
                        Date tglDendaPembayaranPertama = null;
                        if (listPembayaran.size() > 0) {
                            for (int x = 0; x < listPembayaran.size(); ++x) {
                                PaymentPbb paymentPbb = (PaymentPbb) listPembayaran.get(x);
                                totalPembayaran += paymentPbb.getJmlSpptYgDibayar() - paymentPbb.getDendaSppt();
                                pembayaranDenda += paymentPbb.getDendaSppt();
                                if (paymentPbb.getJmlSpptYgDibayar() - paymentPbb.getDendaSppt() > (double) 0.0F) {
                                    tglDendaSeharusnya = paymentPbb.getTglPembayaranSppt();
                                }

                                if (paymentPbb.getPembayaranSpptKe() == (double) 1.0F) {
                                    tglDendaPembayaranPertama = paymentPbb.getTglPembayaranSppt();
                                    pembayaranPertama = paymentPbb.getJmlSpptYgDibayar() - paymentPbb.getDendaSppt();
                                }
                            }
                        }

                        if (tglDendaSeharusnya != null && totalPembayaran >= jumlahTagihan) {
                            endCalendar.setTime(tglDendaSeharusnya);
                            diffYear = endCalendar.get(1) - startCalendar.get(1);
                            diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar.get(2);
                            if (endCalendar.get(5) > startCalendar.get(5) && endCalendar.get(5) != 31 && endCalendar.get(5) != 30 && startCalendar.get(5) != 31 && startCalendar.get(5) != 30) {
                                ++diffMonth;
                            }

                            if (diffMonth < 0 && totalPembayaran >= jumlahTagihan) {
                                tunggakan = 0;
                                typePembayaran = 2;
                            } else if (diffMonth < 0) {
                                String date = "2018-09-28";
                                typePembayaran = 1;
                                Date dtNow = (new SimpleDateFormat("yyyy-MM-dd")).parse(date);
                                endCalendar.setTime(new Date());
                                diffYear = endCalendar.get(1) - startCalendar.get(1);
                                diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar.get(2);
                                if (endCalendar.get(5) > startCalendar.get(5) && endCalendar.get(5) != 31 && endCalendar.get(5) != 30 && startCalendar.get(5) != 31 && startCalendar.get(5) != 30) {
                                    ++diffMonth;
                                }

                                if (diffMonth > 0) {
                                    tunggakan = diffMonth;
                                }
                            } else {
                                tunggakan = diffMonth;
                                typePembayaran = 1;
                                if (tglDendaPembayaranPertama != null) {
                                    endCalendar.setTime(tglDendaPembayaranPertama);
                                    diffYear = endCalendar.get(1) - startCalendar.get(1);
                                    diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar.get(2);
                                    if (endCalendar.get(5) > startCalendar.get(5) && endCalendar.get(5) != 31 && endCalendar.get(5) != 30 && startCalendar.get(5) != 31 && startCalendar.get(5) != 30) {
                                        ++diffMonth;
                                    }

                                    if (jumlahTagihan - pembayaranPertama >= (double) 0.0F && diffMonth > 0) {
                                        typePembayaran = 2;
                                    }
                                }
                            }
                        } else if (tglDendaPembayaranPertama != null && jumlahTagihan - pembayaranPertama <= (double) 0.0F) {
                            endCalendar.setTime(tglDendaPembayaranPertama);
                            typePembayaran = 2;
                            diffYear = endCalendar.get(1) - startCalendar.get(1);
                            diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar.get(2);
                            if (endCalendar.get(5) > startCalendar.get(5) && endCalendar.get(5) != 31 && endCalendar.get(5) != 30 && startCalendar.get(5) != 31 && startCalendar.get(5) != 30) {
                                ++diffMonth;
                            }

                            tunggakan = diffMonth;
                        } else {
                            String date = "2018-09-28";
                            typePembayaran = 3;
                            Date dtNow = (new SimpleDateFormat("yyyy-MM-dd")).parse(date);
                            endCalendar.setTime(new Date());
                            diffYear = endCalendar.get(1) - startCalendar.get(1);
                            diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar.get(2);
                            if (endCalendar.get(5) > startCalendar.get(5) && endCalendar.get(5) != 31 && endCalendar.get(5) != 30 && startCalendar.get(5) != 31 && startCalendar.get(5) != 30) {
                                ++diffMonth;
                            }

                            if (diffMonth > 0) {
                                tunggakan = diffMonth;
                            }
                        }

                        double persentaseDenda = (double) 0.0F;
                        if (tunggakan > 0) {
                            if (tunggakan > 24) {
                                persentaseDenda = 0.48;
                            } else {
                                persentaseDenda = (double) tunggakan * 0.02;
                            }
                        }

                        double denda = (double) 0.0F;
                        if (typePembayaran == 1) {
                            denda = Math.ceil((jumlahTagihan - pembayaranPertama) * persentaseDenda - pembayaranDenda);
                        } else if (typePembayaran == 2) {
                            denda = Math.ceil(jumlahTagihan * persentaseDenda - pembayaranDenda);
                        } else if (typePembayaran == 3) {
                            denda = Math.ceil((jumlahTagihan - totalPembayaran) * persentaseDenda);
                        }

                        if (denda < (double) 0.0F) {
                            denda = (double) 0.0F;
                        }

                        try {
                            String sDate1 = "2021-01-01";
                            Date dateDenda = (new SimpleDateFormat("yyyy-MM-dd")).parse(sDate1);
                            if ((new Date()).before(dateDenda)) {
                                denda = (double) 0.0F;
                            }
                        } catch (Exception var42) {
                        }

                        pbb.setTerbilang("");
                        double totPambayaran = (double) 0.0F;
                        if (jumlahTagihan - totalPembayaran > (double) 0.0F) {
                            totPambayaran = jumlahTagihan - totalPembayaran;
                        }

                        double ygHarusDibayar = totPambayaran + denda;

                        try {
                            pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
                        } catch (Exception var41) {
                        }

                        TagihanInsert tagihanInsert = new TagihanInsert();
                        tagihanInsert.setsUser(AppSetting.USERNAME_PBB);
                        tagihanInsert.setSPassword(AppSetting.PWD_PBB);
                        tagihanInsert.setSNoId("" + pbb.getId());
                        tagihanInsert.setSNama("" + pbb.getNama());
                        tagihanInsert.setJumTagihan(ygHarusDibayar);
                        tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);
                        tagihanInsert.setSKet_1("" + pbb.getNpwpd());
                        tagihanInsert.setSKet_2("" + pbb.getAlamat());
                        tagihanInsert.setSKet_3("" + pbb.getLetakObjectPajak());
                        tagihanInsert.setSKet_4("" + pbb.getTahun());
                        tagihanInsert.setSKet_5("" + pbb.getTglJatuhTempo());
                        tagihanInsert.setSKet_6("" + pbb.getLuasBumi());
                        tagihanInsert.setSKet_7("" + pbb.getLuasBangunan());
                        tagihanInsert.setSKet_8("" + pbb.getnJOPBumi());
                        tagihanInsert.setSKet_9("" + pbb.getnJOPBangunan());
                        tagihanInsert.setSKet_10("" + pbb.getnJOPTKP());

                        try {
                            pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
                        } catch (Exception var40) {
                        }

                        tagihanInsert.setSKet_11("" + pbb.getDenda());
                        pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + pbb.getTarifSppt() * pbb.getNjkpSppt() / (double) 100.0F + " % + " + pbb.getDenda());
                        tagihanInsert.setSKet_12("" + pbb.getFormula());
                        if (!pbb.getJumlahTagihan().equals("")) {
                            double total = Double.valueOf(pbb.getJumlahTagihan());
                            long mylong = (long) total;
                            ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                            pbb.setTerbilang(convert.getText() + " rupiah ");
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        } else {
                            tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                        }

                        String resp_code = "";
                        boolean cekHistory = false;
                        if (!cekHistory) {
                            resp_code = echo.action(tagihanInsert);
                            massage = "Insert ID " + pbb.getNpwpd() + " Proses : " + resp_code;
                            if (resp_code.equals("00")) {
                                DTaxManagerPbb dTaxManagerPbbx = new DTaxManagerPbb();
                                if (dTaxManagerPbbx.getStatusAutoUpload().length() > 0) {
                                    DTaxManagerPbb.statusAutoUpload = dTaxManagerPbbx.getStatusAutoUpload() + " Upload berhasil<br><br>";
                                }

                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                logHistory.setId(pbb.getId());
                                logHistory.setNama(pbb.getNama());
                                if (!pbb.getJumlahTagihan().equals("")) {
                                    logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                                } else {
                                    logHistory.setJumlahPajak((double) 0.0F);
                                }

                                logHistory.setTahun(pbb.getTahun());
                                logHistory.setBulan("");
                                logHistory.setInstansi(pbb.getInstansi());
                                if (!pbb.getDenda().equals("")) {
                                    logHistory.setDenda(denda);
                                } else {
                                    logHistory.setDenda((double) 0.0F);
                                }

                                logHistory.setAlamat(pbb.getAlamat());
                                logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());
                                if (!pbb.getLuasBangunan().equals("")) {
                                    logHistory.setLuasBangunan(pbb.getDluasBangunan());
                                } else {
                                    logHistory.setLuasBangunan((double) 0.0F);
                                }

                                if (!pbb.getLuasBumi().equals("")) {
                                    logHistory.setLuasBumi(pbb.getDluasBumi());
                                } else {
                                    logHistory.setLuasBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPBangunan().equals("")) {
                                    logHistory.setnJOPBangunan(pbb.getDnJOPBangunan());
                                } else {
                                    logHistory.setnJOPBangunan((double) 0.0F);
                                }

                                if (!pbb.getnJOPBumi().equals("")) {
                                    logHistory.setnJOPBumi(pbb.getDnJOPBumi());
                                } else {
                                    logHistory.setnJOPBumi((double) 0.0F);
                                }

                                if (!pbb.getnJOPTKP().equals("")) {
                                    logHistory.setnJOPTKP(pbb.getDnJOPTKP());
                                } else {
                                    logHistory.setnJOPTKP((double) 0.0F);
                                }

                                long var65 = PstLogHistoryTransaksi.insertExc(logHistory);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Err Sent CDR :" + e);
            }
        } catch (Exception e) {
            System.out.println("Err Err Sent CDR :" + e);
        }

    }
}
