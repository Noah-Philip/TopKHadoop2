package edu.cs.utexas.HadoopEx;

import java.io.IOException;
import java.util.StringTokenizer;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class WordCountMapper extends Mapper<Object, Text, Text, IntWritable> {

	// Create a hadoop text object to store words
	//private final IntWritable counter = new IntWritable(1);
	private Text word = new Text();
	
	public void map(Object key, Text value, Context context) 
			throws IOException, InterruptedException {
		IntWritable word2 = new IntWritable();
		String[] split = value.toString().split(",");
		String origin = split[4];
		word.set(origin);
		try{
			word2.set((int) Float.parseFloat(split[11]));
			context.write(word, word2);
		}
		catch(NumberFormatException e){}
		
	}
}