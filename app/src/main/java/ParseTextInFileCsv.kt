//package org.loadDocument
//
//import org.apache.commons.csv.CSVFormat
//import org.apache.commons.csv.CSVPrinter
//import org.apache.pdfbox.pdmodel.PDDocument
//import org.apache.pdfbox.text.PDFTextStripper
//
//import java.io.File
//import java.io.FileWriter
//import java.util.regex.Pattern
//
//object ParseTextInFileCsv {
//
//    private val PAGE_HEADER_PATTERN = Pattern.compile("^[-]?\\d+[-]?\\s?\\d{6}[–-]\\d{6}$", Pattern.MULTILINE)
//
//    @JvmStatic
//    fun main(args: Array<String>) {
//        val inputFile = File("C:/Users/drew/Desktop/testGeorgCav.pdf")
//
//        val text = PDDocument.load(inputFile).use { document ->
//            PDFTextStripper().getText(document)
//        }
//
//        val cleanedText = cleanText(text)
//        val parsedData = parseAllHeroes(cleanedText)
//
//        // 3. Запись в CSV
//        writeToCSV(parsedData, "C:/Users/drew/Desktop/fileNumber.csv", "номер")
//        writeToCSV(parsedData, "C:/Users/drew/Desktop/fileFIO.csv", "ФИО")
//        writeToCSV(parsedData, "C:/Users/drew/Desktop/fileDescription.csv", "описание")
//
//        println("end parsing")
//    }
//
//     fun cleanText(text: String): String {
//        val matcher = PAGE_HEADER_PATTERN.matcher(text)
//        return matcher.replaceAll("").trim()
//    }
//
//    fun parseAllHeroes(text: String): List<Array<String>> {
//        val result = mutableListOf<Array<String>>()
//
//        // Улучшенный regex:
//        // 1. (\d{6}) - номер
//        // 2. ([А-ЯЁ\s\-]+[а-яё]+(?:\s+[а-яё]+)?) - ФИО (с учетом дефисов и возможных двух имен/отчеств)
//        // 3. [—\-] - разделитель
//        // 4. ([\s\S]+?) - описание до следующего номера
//        val complexRegex = Regex("""(\d{6})\s+([А-ЯЁ\s\-]+[а-яё][А-ЯЁа-яё\s\-]+)\s+[—\-]\s+([\s\S]+?)(?=\n\s*\d{6}|\z)""")
//
//        complexRegex.findAll(text).forEach { match ->
//            val id = match.groupValues[1]
//            val fio = match.groupValues[2].trim()
//
//            // Очистка описания:
//            val description = match.groupValues[3]
//                .replace(Regex("""-\s*\n\s*"""), "") // Удаляем переносы слов: "офи- \n цер" -> "офицер"
//                .replace(Regex("""\s+"""), " ")      // Заменяем любые пачки пробелов/переносов на один пробел
//                .trim()
//
//            result.add(arrayOf(id, fio, description))
//        }
//        return result
//    }
//
//
//    private fun writeToCSV(data: List<Array<String>>, filename: String, columnName: String) {
//        FileWriter(filename).use { fileWriter ->
//            CSVPrinter(fileWriter, CSVFormat.DEFAULT).use { csvPrinter ->
//                val columnIndex = when (columnName.lowercase()) {
//                    "номер" -> 0
//                    "фио" -> 1
//                    else -> 2
//                }
//                for (row in data) {
//                    csvPrinter.printRecord(row[columnIndex])
//                }
//            }
//        }
//    }
//}
