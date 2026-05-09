package com.universl.railwayapp.modal;

import com.universl.smsnotifier.Constants;

import java.util.Arrays;
import java.util.List;

public class SmsGroupProvider {

    // DEFAULT group (used only on first launch)
    public static SmsGroup getDefaultGroup() {
        return new SmsGroup(
                // MOBITEL
                new SmsConfig(
                        "Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n",
                        "6LKR + Tax P/D",
                        "APP_003458",
                        "4184934dbab4fa80e7f746045976ee9e",
                        Constants.API_TYPE_MOBI
                ),
                // DIALOG
                new SmsConfig(
                        "Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n",
                        "6LKR + Tax P/D",
                        "APP_058366",
                        "32a3005155207dcdfb454041a8ad26d9",
                        Constants.API_TYPE_IDEAMART
                ),
                // HUTCH & AIRTEL
                new SmsConfig(
                        "Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n",
                        "6LKR + Tax P/D",
                        "APP_058366",
                        "32a3005155207dcdfb454041a8ad26d9",
                        Constants.API_TYPE_IDEAMART
                )
        );
    }

    // RANDOM groups (used after first launch)
    public static List<SmsGroup> getRandomGroups() {
        return Arrays.asList(
                new SmsGroup(
                        new SmsConfig("Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n","6LKR + Tax P/D","APP_003458","4184934dbab4fa80e7f746045976ee9e",Constants.API_TYPE_MOBI),
                        new SmsConfig("Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n","6LKR + Tax P/D","APP_058366","32a3005155207dcdfb454041a8ad26d9",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("Dumriya pramada weem, wada warjana, anathuru gana esanin sms magin dana ganeemata kamathida?\n","6LKR + Tax P/D","APP_058366","32a3005155207dcdfb454041a8ad26d9",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("Supiri App eke Pro Version eka Activate kara ganeemata kamathida?\n","6LKR + Tax P/D","APP_008649","9d139d41ba134e697e3ad4be4bd3788e",Constants.API_TYPE_MOBI),
                        new SmsConfig("විශේෂිත ආහාර වට්ටෝරු SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_057816","d234ee355a39f1e10fd22df4290129d6",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("විශේෂිත ආහාර වට්ටෝරු SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_057816","d234ee355a39f1e10fd22df4290129d6",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("දරුවාගේ පෝෂණය, දරුවාගේ මානසික වර්ධනය, ගර්භණී සමය ගැන උපදෙස් SMS මගින් ලබා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_003228","99a269f27afcab39479f419402af228c",Constants.API_TYPE_MOBI),
                        new SmsConfig("දරුවාගේ පෝෂණය, දරුවාගේ මානසික වර්ධනය, ගර්භණී සමය ගැන උපදෙස් SMS මගින් ලබා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_051914","6972a1470a4a1a2f77763745e60198d2",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("දරුවාගේ පෝෂණය, දරුවාගේ මානසික වර්ධනය, ගර්භණී සමය ගැන උපදෙස් SMS මගින් ලබා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_051914","6972a1470a4a1a2f77763745e60198d2",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("Supiri App eke Pro Version eka Activate kara ganeemata kamathida?\n","6LKR + Tax P/D","APP_008649","9d139d41ba134e697e3ad4be4bd3788e",Constants.API_TYPE_MOBI),
                        new SmsConfig("Supiri App eke Pro Version eka Activate kara ganeemata kamathida?\n","6LKR + Tax P/D","APP_066552","ca839b53e60983df809c6ec75ea2c7ea",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("Supiri App eke Pro Version eka Activate kara ganeemata kamathida?\n","6LKR + Tax P/D","APP_066552","ca839b53e60983df809c6ec75ea2c7ea",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("ඔබේ ආදරණියන් ලංකාවේ කොතැනක සිටියත් එසැනින් ඔබගේ ජංගම දුරකතනය හරහා දැනගන්න. ඔබේ පෙම්වතා-පෙම්වතිය,දුවා දරුවන් Phone එක Silent දාලද ? Number Busy ද ? මොන දේ උනත් ලංකාවේ කොහේ සිටියත් තත්පර 5න් SMS එකකින් හොයා ගන්න කැමති ද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_007824","804f936f21584e89c2fcd48dafe4fbf3",Constants.API_TYPE_MOBI),
                        new SmsConfig("ඔබේ ආදරණියන් ලංකාවේ කොතැනක සිටියත් එසැනින් ඔබගේ ජංගම දුරකතනය හරහා දැනගන්න. ඔබේ පෙම්වතා-පෙම්වතිය,දුවා දරුවන් Phone එක Silent දාලද ? Number Busy ද ? මොන දේ උනත් ලංකාවේ කොහේ සිටියත් තත්පර 5න් SMS එකකින් හොයා ගන්න කැමති ද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_029070","d2abb8a88f59e9198908b59378f1b838",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("ලොතරැයි ජය ගැනීමට, ජය අංක දැනගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_064877","8771c9336089572a7bce594d75018333",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("Do you like to SMS with your Partner, Crushes, Loved ones or Friends throughout the day for\n","6LKR + Tax P/D","APP_003748","7275fe5b5f2a22e0c451631ec7fbdb55",Constants.API_TYPE_MOBI),
                        new SmsConfig("Do you like to SMS with your Partner, Crushes, Loved ones or Friends throughout the day for\n","6LKR + Tax P/D","APP_005199","1219fce95325d486c2aa4c3d108c8be7",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("Obe sahakaru/ sahakariya ho mithuru mithuriyan samga dawasa pura sms magin chat kireemta kamathida?\n","6LKR + Tax P/D","APP_005199","1219fce95325d486c2aa4c3d108c8be7",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("ලග්න පලාපල දිනපතා SMS මගින් දැන ගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_003227","5b9692efb68a2aca814890814dd59168",Constants.API_TYPE_MOBI),
                        new SmsConfig("ලග්න පලාපල දිනපතා SMS මගින් දැන ගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_051834","ebcebfddd9e4e30e9335ba329b72859e",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("ලග්න පලාපල දිනපතා SMS මගින් දැන ගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_051834","ebcebfddd9e4e30e9335ba329b72859e",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("දිනපතා කාලගුණ අනාවැකිය SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න\n","6LKR + Tax P/D","APP_003457","d4663085242ba428183000ddf1c2f571",Constants.API_TYPE_MOBI),
                        new SmsConfig("දිනපතා කාලගුණ අනාවැකිය SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න\n","6LKR + Tax P/D","APP_043211","7080d60f84e3c72b978012052c64cf67",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("දිනපතා කාලගුණ අනාවැකිය SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න\n","6LKR + Tax P/D","APP_043211","7080d60f84e3c72b978012052c64cf67",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("ලොතරැයි ජය ගැනීමට, ජය අංක දැනගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_007964","3d1980ecb47d3a0d32d7c3192fbf7224",Constants.API_TYPE_MOBI),
                        new SmsConfig("ලොතරැයි ජය ගැනීමට, ජය අංක දැනගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_064877","8771c9336089572a7bce594d75018333",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("ලොතරැයි ජය ගැනීමට, ජය අංක දැනගැනීමට කැමතිද?\n","6LKR + Tax P/D","APP_007964","3d1980ecb47d3a0d32d7c3192fbf7224",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("දිනපතා රාහු කාලය SMS මගින් දැන ගැනීමට කැමති ද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_000786","c03b96e499885551c710fc149317565d",Constants.API_TYPE_MOBI),
                        new SmsConfig("දිනපතා රාහු කාලය SMS මගින් දැන ගැනීමට කැමති ද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_043747","2be8060974b8176e64be21297abf3727",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("දිනපතා රාහු කාලය SMS මගින් දැන ගැනීමට කැමති ද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_043747","2be8060974b8176e64be21297abf3727",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("Do you like to SMS with your Partner, Crushes, Loved ones or Friends throughout the day for\n","6LKR + Tax P/D","APP_003748","7275fe5b5f2a22e0c451631ec7fbdb55",Constants.API_TYPE_MOBI),
                        new SmsConfig("දිනපතා හිතට වදින වදන්  SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_058367","17f8d76b39ab9e86f9bf88b09b7cfa86",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("දිනපතා හිතට වදින වදන්  SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_058367","17f8d76b39ab9e86f9bf88b09b7cfa86",Constants.API_TYPE_IDEAMART)
                ),
                new SmsGroup(
                        new SmsConfig("Do you like to SMS with your Partner, Crushes, Loved ones or Friends throughout the day for\n","6LKR + Tax P/D","APP_003748","7275fe5b5f2a22e0c451631ec7fbdb55",Constants.API_TYPE_MOBI),
                        new SmsConfig("දිනපතා ආදර වදන්  SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_051744","036bbebb9cd3907fc4c1745c56d56223",Constants.API_TYPE_IDEAMART),
                        new SmsConfig("දිනපතා ආදර වදන්  SMS මගින් ගෙන්වා ගැනීමට කැමතිද?\n" + "ඔබේ දුරකතන අංකය ඇතුලත් කරන්න.\n","6LKR + Tax P/D","APP_051744","036bbebb9cd3907fc4c1745c56d56223",Constants.API_TYPE_IDEAMART)
                )
                // add remaining groups here (up to 10)
        );
    }
}


